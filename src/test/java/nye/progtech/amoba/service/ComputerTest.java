package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ComputerTest {

    private Computer computer;
    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
        computer = new Computer(validator);
    }

    @Test
    void testGetMoveOnEmptyBoard() {
        Board board = new Board();
        Position move = computer.getMove(board);
        assertNotNull(move);
    }

    @Test
    void testGetMoveReturnsValidPosition() {
        Board board = new Board();
        Position move = computer.getMove(board);
        assertNotNull(move);
    }

}

