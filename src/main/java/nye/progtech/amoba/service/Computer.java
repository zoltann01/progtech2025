package nye.progtech.amoba.service;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;

import java.util.List;
import java.util.Random;

/**
 * Gépi játékos - random lépés generálás.
 */
public class Computer {

    private final Validator validator;
    private final Random random;

    public Computer(Validator validator) {
        this.validator = validator;
        this.random = new Random();
    }

    /**
     * Random érvényes lépés választás.
     */
    public Position getMove(Board board) {
        List<Position> validMoves = validator.getValidMoves(board);
        if (validMoves.isEmpty()) {
            return null;
        }
        int index = random.nextInt(validMoves.size());
        return validMoves.get(index);
    }

}

