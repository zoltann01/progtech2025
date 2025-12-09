package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Symbol;

/**
 * Nyerés ellenőrzés - 4 egymás mellett.
 */
public class Winchecker {

    /**
     * Nyerés ellenőrzés adott jelre.
     */
    public boolean checkWin(Board board, Symbol symbol) {
        if (symbol == Symbol.EMPTY) {
            return false;
        }

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (board.getAt(i, j) == symbol) {
                    if (checkDirection(board, i, j, 0, 1, symbol) ||
                            checkDirection(board, i, j, 1, 0, symbol) ||
                            checkDirection(board, i, j, 1, 1, symbol) ||
                            checkDirection(board, i, j, 1, -1, symbol)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean checkDirection(Board board, int row, int col, int drow, int dcol, Symbol symbol) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            int newRow = row + i * drow;
            int newCol = col + i * dcol;
            if (newRow >= 0 && newRow < 10 && newCol >= 0 && newCol < 10) {
                if (board.getAt(newRow, newCol) == symbol) {
                    count++;
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        return count >= 4;
    }

}

