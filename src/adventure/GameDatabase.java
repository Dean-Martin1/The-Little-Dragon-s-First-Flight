package adventure;

import java.sql.*;
import java.util.List;

/**
 * Manages player results using an embedded Apache Derby database.
 */
public class GameDatabase {

    private static final String URL = "jdbc:derby:EmberScores;create=true";

    /**
     * Creates the database table when necessary
     * and retrieves previous player results.
     */
    public void load(List<RunResult> results) throws SQLException {

        try (Connection db = DriverManager.getConnection(URL);
             Statement sql = db.createStatement()) {

            // Check whether the FLIGHTS table already exists.

            try (ResultSet tables = db.getMetaData().getTables(null, "APP", "FLIGHTS", null)) {

                if (!tables.next()) {

                    String createTable = "CREATE TABLE FLIGHTS ("
                            + "ID VARCHAR(36) PRIMARY KEY, "
                            + "PLAYER_NAME VARCHAR(40), "
                            + "OUTCOME VARCHAR(40), "
                            + "POINTS INT, "
                            + "MINUTES_LEFT INT, "
                            + "SOLVED INT, "
                            + "MISSED INT)";

                    sql.executeUpdate(createTable);
                }
            }

            // Retrieve the saved game results.

            try (ResultSet rows = sql.executeQuery("SELECT * FROM FLIGHTS")) {

                while (rows.next()) {

                    String id = rows.getString(1);
                    String player = rows.getString(2);
                    String ending = rows.getString(3);

                    int score = rows.getInt(4);
                    int minutes = rows.getInt(5);
                    int correct = rows.getInt(6);
                    int wrong = rows.getInt(7);

                    RunResult result = new RunResult(id, player, ending, score, minutes, correct, wrong);

                    results.add(result);
                }
            }
        }
    }

    /**
     * Saves a completed game result using a PreparedStatement.
     */
    public void save(RunResult result) throws SQLException {

        String insert = "INSERT INTO FLIGHTS VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection db = DriverManager.getConnection(URL);
             PreparedStatement sql = db.prepareStatement(insert)) {

            sql.setString(1, result.id);
            sql.setString(2, result.player);
            sql.setString(3, result.ending);

            sql.setInt(4, result.score);
            sql.setInt(5, result.minutes);
            sql.setInt(6, result.correct);
            sql.setInt(7, result.wrong);

            sql.executeUpdate();
        }
    }
}