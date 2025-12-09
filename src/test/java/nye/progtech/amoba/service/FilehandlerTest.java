package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Gamestate;
import nye.progtech.amoba.model.Player;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FilehandlerTest {

    private Filehandler filehandler;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        filehandler = new Filehandler();
    }

    @Test
    void testSaveAndLoad() throws IOException {
        Board board = new Board();
        board = board.withMove(new Position(5, 5), Symbol.X);
        board = board.withMove(new Position(5, 6), Symbol.O);
        Gamestate state = new Gamestate(board, Player.HUMAN, false, null, "TestPlayer");

        File file = tempDir.resolve("test.txt").toFile();
        filehandler.save(state, file.getAbsolutePath());

        Gamestate loaded = filehandler.load(file.getAbsolutePath());
        assertNotNull(loaded);
        assertEquals("TestPlayer", loaded.getPlayerName());
        assertEquals(Player.HUMAN, loaded.getCurrentPlayer());
        assertEquals(Symbol.X, loaded.getBoard().getAt(5, 5));
        assertEquals(Symbol.O, loaded.getBoard().getAt(5, 6));
    }

    @Test
    void testSaveEmptyBoard() throws IOException {
        Board board = new Board();
        Gamestate state = new Gamestate(board, Player.HUMAN, false, null, "Player1");

        File file = tempDir.resolve("empty.txt").toFile();
        filehandler.save(state, file.getAbsolutePath());

        Gamestate loaded = filehandler.load(file.getAbsolutePath());
        assertNotNull(loaded);
        assertEquals("Player1", loaded.getPlayerName());
    }

}

