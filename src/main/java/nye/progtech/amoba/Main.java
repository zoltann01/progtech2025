package nye.progtech.amoba;

import nye.progtech.amoba.model.Gamestate;
import nye.progtech.amoba.model.Player;
import nye.progtech.amoba.model.Position;
import nye.progtech.amoba.persistence.Stats;
import nye.progtech.amoba.persistence.Statsdao;
import nye.progtech.amoba.service.Engine;
import nye.progtech.amoba.service.Filehandler;
import nye.progtech.amoba.service.Highscore;
import nye.progtech.amoba.ui.Console;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

/**
 * Főprogram.
 */
public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final String SAVE_FILE = "game.txt";

    /**
     * Belépési pont.
     */
    public static void main(String[] args) {
        Console console = new Console();
        Engine engine = new Engine();
        Filehandler filehandler = new Filehandler();
        Statsdao statsdao = new Statsdao();
        Highscore highscore = new Highscore();

        try {
            statsdao.init();
            engine.setStatsdao(statsdao);
        } catch (SQLException e) {
            logger.error("Hiba az adatbazis inicializalasakor", e);
            console.print("Figyelem: adatbazis nem elerheto, statistikat nem lehet menteni.");
        }

        console.print("=== AMOBA JATEK ===");
        console.print("");

        showMenu(console, engine, filehandler, statsdao, highscore);

        statsdao.close();
    }

    private static void showMenu(Console console, Engine engine, Filehandler filehandler,
                                  Statsdao statsdao, Highscore highscore) {
        while (true) {
            console.print("\n--- MENU ---");
            console.print("1. Uj jatek");
            console.print("2. Jatek betoltese");
            console.print("3. High Score");
            console.print("4. Kilepes");
            String choice = console.readLine("> ");

            if (choice.equals("1")) {
                String playerName = console.readLine("Add meg a nevedet: ");
                engine.newGame(playerName);
                gameLoop(console, engine, filehandler);
            } else if (choice.equals("2")) {
                File saveFile = new File(SAVE_FILE);
                if (saveFile.exists()) {
                    try {
                        Gamestate loaded = filehandler.load(SAVE_FILE);
                        engine.loadGame(loaded);
                        console.print("Jatek betoltve!");
                        gameLoop(console, engine, filehandler);
                    } catch (Exception e) {
                        logger.error("Hiba a betoltes soran", e);
                        console.print("Hiba tortent a betoltes soran.");
                    }
                } else {
                    console.print("Nincs mentett jatek.");
                }
            } else if (choice.equals("3")) {
                try {
                    List<Stats> top = statsdao.getTop(10);
                    console.print(highscore.format(top));
                } catch (SQLException e) {
                    logger.error("Hiba a high score lekeresekor", e);
                    console.print("Hiba tortent a high score lekeresekor.");
                }
            } else if (choice.equals("4")) {
                console.print("Viszlat!");
                break;
            } else {
                console.print("Ervenytelen valasztas!");
            }
        }
    }

    private static void gameLoop(Console console, Engine engine, Filehandler filehandler) {
        while (true) {
            Gamestate state = engine.getState();

            console.printBoard(state.getBoard());

            if (state.isGameOver()) {
                if (state.getWinner() == Player.HUMAN) {
                    console.print("Gratulalok! Nyertel!");
                } else if (state.getWinner() == Player.COMPUTER) {
                    console.print("A gep nyert. Probalj ujra!");
                } else {
                    console.print("Dontetlen!");
                }
                break;
            }

            if (state.getCurrentPlayer() == Player.HUMAN) {
                console.print("Parancsok: lepes (pl: E5), mentes (m), vissza (v)");
                String input = console.readLine("> ");

                if (input.equalsIgnoreCase("v")) {
                    break;
                } else if (input.equalsIgnoreCase("m")) {
                    try {
                        filehandler.save(state, SAVE_FILE);
                        console.print("Jatek mentve!");
                    } catch (Exception e) {
                        logger.error("Hiba a mentes soran", e);
                        console.print("Hiba tortent a mentes soran.");
                    }
                } else {
                    try {
                        Position pos = Position.fromString(input);
                        if (!engine.makeMove(pos)) {
                            console.print("Ervenytelen lepes! Probald ujra.");
                        }
                    } catch (Exception e) {
                        console.print("Hibas bemenet! Hasznald a formatum: E5");
                    }
                }
            }
        }
    }

}

