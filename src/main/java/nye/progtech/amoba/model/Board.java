package nye.progtech.amoba.model;

import java.util.Arrays;

/**
 * Játéktábla 10x10.
 */
public class Board {

    private final Symbol[][] cells;

    /**
     * Konstruktor üres táblával.
     */
    public Board() {
        this.cells = new Symbol[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                cells[i][j] = Symbol.EMPTY;
            }
        }
    }

    /**
     * Konstruktor meglévő táblával.
     */
    public Board(Symbol[][] cells) {
        this.cells = new Symbol[10][10];
        for (int i = 0; i < 10; i++) {
            this.cells[i] = Arrays.copyOf(cells[i], 10);
        }
    }

    /**
     * Jel lekérése pozícióról.
     */
    public Symbol getAt(Position position) {
        return cells[position.getRow()][position.getCol()];
    }

    /**
     * Jel lekérése koordinátákról.
     */
    public Symbol getAt(int row, int col) {
        return cells[row][col];
    }

    /**
     * Új tábla létrehozás lépéssel.
     */
    public Board withMove(Position position, Symbol symbol) {
        Symbol[][] newCells = new Symbol[10][10];
        for (int i = 0; i < 10; i++) {
            newCells[i] = Arrays.copyOf(cells[i], 10);
        }
        newCells[position.getRow()][position.getCol()] = symbol;
        return new Board(newCells);
    }

    public Symbol[][] getCells() {
        Symbol[][] copy = new Symbol[10][10];
        for (int i = 0; i < 10; i++) {
            copy[i] = Arrays.copyOf(cells[i], 10);
        }
        return copy;
    }

}

