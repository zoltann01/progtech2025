package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Gamestate;
import nye.progtech.amoba.model.Player;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import nye.progtech.amoba.persistence.Statsdao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;

/**
 * Játék motor - játéklogika koordináció.
 */
public class Engine {

    private static final Logger logger = LoggerFactory.getLogger(Engine.class);

    private Gamestate currentState;
    private final Validator validator;
    private final Winchecker winchecker;
    private final Computer computer;
    private Statsdao statsdao;

    public Engine() {
        this.validator = new Validator();
        this.winchecker = new Winchecker();
        this.computer = new Computer(validator);
    }

    public void setStatsdao(Statsdao statsdao) {
        this.statsdao = statsdao;
    }

    /**
     * Új játék kezdése.
     */
    public void newGame(String playerName) {
        Board board = new Board();
        this.currentState = new Gamestate(board, Player.HUMAN, false, null, playerName);
        logger.info("Uj jatek indul: {}", playerName);
    }

    /**
     * Játékállás betöltése.
     */
    public void loadGame(Gamestate state) {
        this.currentState = state;
        logger.info("Jatek betoltve");
    }

    /**
     * Humán lépés végrehajtása.
     */
    public boolean makeMove(Position position) {
        if (currentState.isGameOver()) {
            logger.warn("A jatek mar veget ert");
            return false;
        }

        if (currentState.getCurrentPlayer() != Player.HUMAN) {
            logger.warn("Nem a human jatekos kovetkezik");
            return false;
        }

        if (!validator.isValid(currentState.getBoard(), position)) {
            logger.warn("Ervenytelen lepes: {}", position);
            return false;
        }

        Board newBoard = currentState.getBoard().withMove(position, Symbol.X);
        logger.info("Human lepes: {}", position);

        if (winchecker.checkWin(newBoard, Symbol.X)) {
            currentState = new Gamestate(newBoard, Player.HUMAN, true, Player.HUMAN,
                    currentState.getPlayerName());
            logger.info("Human nyert!");
            saveWinToDatabase();
            return true;
        }

        currentState = new Gamestate(newBoard, Player.COMPUTER, false, null,
                currentState.getPlayerName());

        makeComputerMove();
        return true;
    }

    private void makeComputerMove() {
        if (currentState.isGameOver()) {
            return;
        }

        Position computerPosition = computer.getMove(currentState.getBoard());
        if (computerPosition == null) {
            logger.info("Nincs tobb lepes - dontetlen");
            currentState = new Gamestate(currentState.getBoard(), Player.COMPUTER, true, null,
                    currentState.getPlayerName());
            return;
        }

        Board newBoard = currentState.getBoard().withMove(computerPosition, Symbol.O);
        logger.info("Gep lepes: {}", computerPosition);

        if (winchecker.checkWin(newBoard, Symbol.O)) {
            currentState = new Gamestate(newBoard, Player.COMPUTER, true, Player.COMPUTER,
                    currentState.getPlayerName());
            logger.info("Gep nyert!");
            return;
        }

        currentState = new Gamestate(newBoard, Player.HUMAN, false, null,
                currentState.getPlayerName());
    }

    private void saveWinToDatabase() {
        if (statsdao != null && currentState.getWinner() == Player.HUMAN) {
            try {
                statsdao.saveWin(currentState.getPlayerName());
            } catch (SQLException e) {
                logger.error("Hiba a gyozelem mentese soran", e);
            }
        }
    }

    public Gamestate getState() {
        return currentState;
    }

}



