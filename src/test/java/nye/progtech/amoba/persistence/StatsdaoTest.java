package nye.progtech.amoba.persistence;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StatsdaoTest {

    private Statsdao statsdao;

    @BeforeEach
    void setUp() throws SQLException {
        statsdao = new Statsdao();
        statsdao.init();
    }

    @AfterEach
    void tearDown() {
        statsdao.close();
    }

    @Test
    void testSaveWin() throws SQLException {
        statsdao.saveWin("TestPlayer");
        List<Stats> top = statsdao.getTop(10);
        boolean found = false;
        for (Stats s : top) {
            if (s.getPlayerName().equals("TestPlayer")) {
                found = true;
                assertTrue(s.getWins() >= 1);
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    void testSaveMultipleWins() throws SQLException {
        statsdao.saveWin("Player1");
        statsdao.saveWin("Player1");
        statsdao.saveWin("Player1");
        List<Stats> top = statsdao.getTop(10);
        for (Stats s : top) {
            if (s.getPlayerName().equals("Player1")) {
                assertTrue(s.getWins() >= 3);
                break;
            }
        }
    }

    @Test
    void testGetTop() throws SQLException {
        statsdao.saveWin("PlayerA");
        statsdao.saveWin("PlayerB");
        List<Stats> top = statsdao.getTop(5);
        assertTrue(top.size() > 0);
    }

}

