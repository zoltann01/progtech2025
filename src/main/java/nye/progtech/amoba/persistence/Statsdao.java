package nye.progtech.amoba.persistence;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Adatbázis műveletek.
 */
public class Statsdao {

    private static final Logger logger = LoggerFactory.getLogger(Statsdao.class);
    private static final String DB_URL = "jdbc:h2:./data/amoba";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    private Connection connection;

    /**
     * Adatbázis inicializálás.
     */
    public void init() throws SQLException {
        connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        createTable();
        logger.info("Adatbazis inicializalva");
    }

    private void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS player_stats ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "player_name VARCHAR(100) NOT NULL, "
                + "wins INT DEFAULT 1)";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    /**
     * Győzelem mentése.
     */
    public void saveWin(String playerName) throws SQLException {
        String checkSql = "SELECT id, wins FROM player_stats WHERE player_name = ?";
        try (PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
            checkStmt.setString(1, playerName);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                int wins = rs.getInt("wins");
                String updateSql = "UPDATE player_stats SET wins = ? WHERE id = ?";
                try (PreparedStatement updateStmt = connection.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, wins + 1);
                    updateStmt.setInt(2, id);
                    updateStmt.executeUpdate();
                }
            } else {
                String insertSql = "INSERT INTO player_stats (player_name, wins) VALUES (?, 1)";
                try (PreparedStatement insertStmt = connection.prepareStatement(insertSql)) {
                    insertStmt.setString(1, playerName);
                    insertStmt.executeUpdate();
                }
            }
        }
        logger.info("Gyozelem mentve: {}", playerName);
    }

    /**
     * Top játékosok lekérdezése.
     */
    public List<Stats> getTop(int limit) throws SQLException {
        List<Stats> result = new ArrayList<>();
        String sql = "SELECT player_name, wins FROM player_stats ORDER BY wins DESC LIMIT ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String playerName = rs.getString("player_name");
                int wins = rs.getInt("wins");
                result.add(new Stats(playerName, wins));
            }
        }
        return result;
    }

    /**
     * Kapcsolat lezárása.
     */
    public void close() {
        if (connection != null) {
            try {
                connection.close();
                logger.info("Adatbazis kapcsolat lezarva");
            } catch (SQLException e) {
                logger.error("Hiba a kapcsolat lezarasakor", e);
            }
        }
    }

}

