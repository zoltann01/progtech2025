package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Gamestate;
import nye.progtech.amoba.model.Player;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Fájl kezelés - játékállás mentése és betöltése.
 */
public class Filehandler {

    private static final Logger logger = LoggerFactory.getLogger(Filehandler.class);

    /**
     * Játék mentése fájlba.
     */
    public void save(Gamestate state, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(state.getPlayerName());
            writer.newLine();
            writer.write(state.getCurrentPlayer().name());
            writer.newLine();

            Board board = state.getBoard();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    Symbol symbol = board.getAt(i, j);
                    if (symbol != Symbol.EMPTY) {
                        Position pos = new Position(i, j);
                        writer.write(symbol.name() + "," + pos.toString());
                        writer.newLine();
                    }
                }
            }
            logger.info("Jatek mentve: {}", filename);
        }
    }

    /**
     * Játék betöltése fájlból.
     */
    public Gamestate load(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String playerName = reader.readLine();
            String currentPlayerStr = reader.readLine();
            Player currentPlayer = Player.valueOf(currentPlayerStr);

            Board board = new Board();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Symbol symbol = Symbol.valueOf(parts[0]);
                Position position = Position.fromString(parts[1]);
                board = board.withMove(position, symbol);
            }

            logger.info("Jatek betoltve: {}", filename);
            return new Gamestate(board, currentPlayer, false, null, playerName);
        }
    }

}

