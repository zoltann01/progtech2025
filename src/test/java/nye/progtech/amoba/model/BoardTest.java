package nye.progtech.amoba.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class BoardTest {

    @Test
    void testEmptyBoard() {
        Board board = new Board();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                assertEquals(Symbol.EMPTY, board.getAt(i, j));
            }
        }
    }

    @Test
    void testGetAtPosition() {
        Board board = new Board();
        Position pos = new Position(5, 5);
        assertEquals(Symbol.EMPTY, board.getAt(pos));
    }

    @Test
    void testWithMove() {
        Board board = new Board();
        Position pos = new Position(4, 4);
        Board newBoard = board.withMove(pos, Symbol.X);
        assertEquals(Symbol.X, newBoard.getAt(pos));
        assertEquals(Symbol.EMPTY, board.getAt(pos));
    }

    @Test
    void testImmutability() {
        Board board = new Board();
        Position pos = new Position(3, 3);
        Board newBoard = board.withMove(pos, Symbol.O);
        assertEquals(Symbol.EMPTY, board.getAt(pos));
        assertEquals(Symbol.O, newBoard.getAt(pos));
    }

    @Test
    void testGetCells() {
        Board board = new Board();
        Symbol[][] cells = board.getCells();
        cells[0][0] = Symbol.X;
        assertEquals(Symbol.EMPTY, board.getAt(0, 0));
    }

}

