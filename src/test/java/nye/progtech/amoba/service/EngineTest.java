package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Gamestate;
import nye.progtech.amoba.model.Player;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EngineTest {

    private Engine engine;

    @BeforeEach
    void setUp() {
        engine = new Engine();
    }

    @Test
    void testNewGame() {
        engine.newGame("TestPlayer");
        Gamestate state = engine.getState();
        assertNotNull(state);
        assertEquals("TestPlayer", state.getPlayerName());
        assertEquals(Player.HUMAN, state.getCurrentPlayer());
        assertFalse(state.isGameOver());
    }

    @Test
    void testMakeMoveValid() {
        engine.newGame("Player1");
        Position pos = new Position(5, 5);
        boolean result = engine.makeMove(pos);
        assertTrue(result);
    }

    @Test
    void testMakeMoveInvalid() {
        engine.newGame("Player1");
        Position pos = new Position(0, 0);
        boolean result = engine.makeMove(pos);
        assertFalse(result);
    }

    @Test
    void testLoadGame() {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        Gamestate state = new Gamestate(board, Player.HUMAN, false, null, "Player1");
        engine.loadGame(state);
        assertEquals("Player1", engine.getState().getPlayerName());
    }

}

