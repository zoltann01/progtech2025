package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
    }

    @Test
    void testEmptyBoardOnlyMiddleAllowed() {
        Board board = new Board();
        assertTrue(validator.isValid(board, new Position(4, 4)));
        assertTrue(validator.isValid(board, new Position(4, 5)));
        assertTrue(validator.isValid(board, new Position(5, 4)));
        assertTrue(validator.isValid(board, new Position(5, 5)));
        assertFalse(validator.isValid(board, new Position(0, 0)));
        assertFalse(validator.isValid(board, new Position(9, 9)));
    }

    @Test
    void testOccupiedCell() {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        assertFalse(validator.isValid(board, new Position(5, 5)));
    }

    @Test
    void testNeighborRequired() {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        assertTrue(validator.isValid(board, new Position(4, 4)));
        assertTrue(validator.isValid(board, new Position(5, 4)));
        assertTrue(validator.isValid(board, new Position(6, 6)));
        assertFalse(validator.isValid(board, new Position(0, 0)));
    }

    @Test
    void testOutOfBounds() {
        Board board = new Board();
        assertFalse(validator.isValid(board, new Position(-1, 5)));
        assertFalse(validator.isValid(board, new Position(10, 5)));
        assertFalse(validator.isValid(board, new Position(5, -1)));
        assertFalse(validator.isValid(board, new Position(5, 10)));
    }

    @Test
    void testGetValidMovesEmptyBoard() {
        Board board = new Board();
        List<Position> moves = validator.getValidMoves(board);
        assertTrue(moves.size() == 4);
    }

    @Test
    void testGetValidMovesWithPieces() {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        List<Position> moves = validator.getValidMoves(board);
        assertTrue(moves.size() > 4);
    }

}

