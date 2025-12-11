package nye.progtech.amoba.ui;

import nye.progtech.amoba.model.Board;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.model.Symbol;

import java.util.Scanner;

/**
 * Konzol felhasználói felület.
 */
public class Console {

    private final Scanner scanner;

    public Console() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Tábla kirajzolása.
     */
    public void printBoard(Board board) {
        System.out.println();
        System.out.print("  ");
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        for (int i = 0; i < 10; i++) {
            System.out.printf("%2d ", (i + 1));
            for (int j = 0; j < 10; j++) {
                Symbol symbol = board.getAt(i, j);
                System.out.print(symbol.getChar() + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Szöveg beolvasás.
     */
    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Üzenet kiírás.
     */
    public void print(String message) {
        System.out.println(message);
    }

    /**
     * Pozíció beolvasás (pl: E5).
     */
    public Position readPosition() {
        String input = readLine("Add meg a lepesedet (pl: E5): ");
        try {
            return Position.fromString(input);
        } catch (Exception e) {
            return null;
        }
    }

}

