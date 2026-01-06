package nye.progtech.amoba.service;

import nye.progtech.amoba.persistence.Stats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class HighscoreTest {

    private Highscore highscore;

    @BeforeEach
    void setUp() {
        highscore = new Highscore();
    }

    @Test
    void testFormatEmpty() {
        List<Stats> stats = new ArrayList<>();
        String result = highscore.format(stats);
        assertTrue(result.contains("HIGH SCORE"));
        assertTrue(result.contains("Meg nincs eredmeny"));
    }

    @Test
    void testFormatWithData() {
        List<Stats> stats = new ArrayList<>();
        stats.add(new Stats("Player1", 10));
        stats.add(new Stats("Player2", 5));
        String result = highscore.format(stats);
        assertTrue(result.contains("Player1"));
        assertTrue(result.contains("10"));
        assertTrue(result.contains("Player2"));
        assertTrue(result.contains("5"));
    }

}

