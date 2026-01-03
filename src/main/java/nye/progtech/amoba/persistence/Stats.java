package nye.progtech.amoba.persistence;

/**
 * Játékos statisztika.
 */
public class Stats {

    private String playerName;
    private int wins;

    public Stats() {
    }

    public Stats(String playerName, int wins) {
        this.playerName = playerName;
        this.wins = wins;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

}

