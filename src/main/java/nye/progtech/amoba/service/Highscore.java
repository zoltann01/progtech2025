package nye.progtech.amoba.service;

import nye.progtech.amoba.persistence.Stats;

import java.util.List;

/**
 * High score megjelenítés.
 */
public class Highscore {

    /**
     * Eredménylista formázása.
     */
    public String format(List<Stats> stats) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== HIGH SCORE ===\n");
        if (stats.isEmpty()) {
            sb.append("Meg nincs eredmeny.\n");
        } else {
            int position = 1;
            for (Stats s : stats) {
                sb.append(position).append(". ")
                        .append(s.getPlayerName())
                        .append(" - ")
                        .append(s.getWins())
                        .append(" gyozelem\n");
                position++;
            }
        }
        sb.append("==================\n");
        return sb.toString();
    }

}

