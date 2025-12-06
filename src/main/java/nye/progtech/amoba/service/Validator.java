package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;

import java.util.ArrayList;
import java.util.List;

/**
 * Lépés validálás.
 */
public class Validator {

    /**
     * Lépés ellenőrzés.
     */
    public boolean isValid(Board board, Position position) {
        int row = position.getRow();
        int col = position.getCol();

        if (row < 0 || row >= 10 || col < 0 || col >= 10) {
            return false;
        }

        if (board.getAt(position) != Symbol.EMPTY) {
            return false;
        }

        if (isEmpty(board)) {
            return isMiddle(row, col);
        }

        return hasNeighbor(board, row, col);
    }

    /**
     * Összes érvényes lépés.
     */
    public List<Position> getValidMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Position pos = new Position(i, j);
                if (isValid(board, pos)) {
                    moves.add(pos);
                }
            }
        }
        return moves;
    }

    private boolean isEmpty(Board board) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (board.getAt(i, j) != Symbol.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isMiddle(int row, int col) {
        return (row == 4 || row == 5) && (col == 4 || col == 5);
    }

    private boolean hasNeighbor(Board board, int row, int col) {
        int[] drow = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dcol = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int newRow = row + drow[i];
            int newCol = col + dcol[i];
            if (newRow >= 0 && newRow < 10 && newCol >= 0 && newCol < 10) {
                if (board.getAt(newRow, newCol) != Symbol.EMPTY) {
                    return true;
                }
            }
        }
        return false;
    }

}

