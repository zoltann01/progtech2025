package nye.progtech.amoba.model;

/**
 * Játékos jelölés a táblán.
 */
public enum Symbol {
    X('X'),
    O('O'),
    EMPTY('.');

    private final char character;

    Symbol(char character) {
        this.character = character;
    }

    public char getChar() {
        return character;
    }

}

