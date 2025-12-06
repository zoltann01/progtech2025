package nye.progtech.amoba.model;

/**
 * Játék aktuális állapota.
 */
public class Gamestate {

    private final Board board;
    private final Player currentPlayer;
    private final boolean gameOver;
    private final Player winner;
    private final String playerName;

    /**
     * Konstruktor.
     */
    public Gamestate(Board board, Player currentPlayer, boolean gameOver, Player winner, String playerName) {
        this.board = board;
        this.currentPlayer = currentPlayer;
        this.gameOver = gameOver;
        this.winner = winner;
        this.playerName = playerName;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getWinner() {
        return winner;
    }

    public String getPlayerName() {
        return playerName;
    }

}

