package nye.progtech.amoba.model;

import java.util.Objects;

/**
 * Pozíció a táblán.
 */
public class Position {

    private final int row;
    private final int col;

    /**
     * Konstruktor.
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Pozíció létrehozás string-ből (pl: "E5").
     */
    public static Position fromString(String input) {
        if (input == null || input.length() < 2) {
            throw new IllegalArgumentException("Hibas pozicio formatum");
        }
        char colChar = Character.toUpperCase(input.charAt(0));
        int col = colChar - 'A';
        int row = Integer.parseInt(input.substring(1)) - 1;
        return new Position(row, col);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Position position = (Position) o;
        return row == position.row && col == position.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        char colChar = (char) ('A' + col);
        return "" + colChar + (row + 1);
    }

}

