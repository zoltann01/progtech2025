package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WincheckerTest {

    private Winchecker winchecker;

    @BeforeEach
    void setUp() {
        winchecker = new Winchecker();
    }

    @Test
    void testHorizontalWin() {
        Board board = new Board();
        board = board.withMove(new Position(5, 3), Symbol.X);
        board = board.withMove(new Position(5, 4), Symbol.X);
        board = board.withMove(new Position(5, 5), Symbol.X);
        board = board.withMove(new Position(5, 6), Symbol.X);
        assertTrue(winchecker.checkWin(board, Symbol.X));
    }

    @Test
    void testVerticalWin() {
        Board board = new Board();
        board = board.withMove(new Position(3, 5), Symbol.O);
        board = board.withMove(new Position(4, 5), Symbol.O);
        board = board.withMove(new Position(5, 5), Symbol.O);
        board = board.withMove(new Position(6, 5), Symbol.O);
        assertTrue(winchecker.checkWin(board, Symbol.O));
    }

    @Test
    void testDiagonalWinDownRight() {
        Board board = new Board();
        board = board.withMove(new Position(3, 3), Symbol.X);
        board = board.withMove(new Position(4, 4), Symbol.X);
        board = board.withMove(new Position(5, 5), Symbol.X);
        board = board.withMove(new Position(6, 6), Symbol.X);
        assertTrue(winchecker.checkWin(board, Symbol.X));
    }

    @Test
    void testDiagonalWinDownLeft() {
        Board board = new Board();
        board = board.withMove(new Position(3, 6), Symbol.O);
        board = board.withMove(new Position(4, 5), Symbol.O);
        board = board.withMove(new Position(5, 4), Symbol.O);
        board = board.withMove(new Position(6, 3), Symbol.O);
        assertTrue(winchecker.checkWin(board, Symbol.O));
    }

    @Test
    void testNoWin() {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        board = board.withMove(new Position(5, 6), Symbol.X);
        board = board.withMove(new Position(5, 7), Symbol.X);
        assertFalse(winchecker.checkWin(board, Symbol.X));
    }

    @Test
    void testEmptySymbol() {
        Board board = new Board();
        assertFalse(winchecker.checkWin(board, Symbol.EMPTY));
    }

}

