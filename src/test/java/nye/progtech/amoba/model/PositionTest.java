package nye.progtech.amoba.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PositionTest {

    @Test
    void testPositionCreation() {
        Position pos = new Position(4, 4);
        assertEquals(4, pos.getRow());
        assertEquals(4, pos.getCol());
    }

    @Test
    void testFromString() {
        Position pos = Position.fromString("E5");
        assertEquals(4, pos.getRow());
        assertEquals(4, pos.getCol());
    }

    @Test
    void testFromStringA1() {
        Position pos = Position.fromString("A1");
        assertEquals(0, pos.getRow());
        assertEquals(0, pos.getCol());
    }

    @Test
    void testFromStringJ10() {
        Position pos = Position.fromString("J10");
        assertEquals(9, pos.getRow());
        assertEquals(9, pos.getCol());
    }

    @Test
    void testFromStringInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Position.fromString("X"));
        assertThrows(IllegalArgumentException.class, () -> Position.fromString(null));
    }

    @Test
    void testToString() {
        Position pos = new Position(4, 4);
        assertEquals("E5", pos.toString());
    }

    @Test
    void testEquals() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        Position pos3 = new Position(2, 5);
        assertEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
    }

    @Test
    void testHashCode() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        assertEquals(pos1.hashCode(), pos2.hashCode());
    }

}

