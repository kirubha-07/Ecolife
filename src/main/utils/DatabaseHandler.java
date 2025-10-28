package main.utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler {
    // ✅ Path to your SQLite DB
    private static final String DB_URL = "jdbc:sqlite:C:/Users/Kirubhakaran/eclipse-workspace/EcoLife/src/resources/ecolife.db";

    // ✅ Toggle this flag (true for testing, false for production)
    private static final boolean DEV_MODE = false;

    public DatabaseHandler() {
        if (DEV_MODE) {
            resetDatabase(); // Drop + recreate table if in development mode
        } else {
            createTableIfNotExists(); // Just create if it doesn’t exist
        }
    }

    /**
     * Drops and recreates the activities table (used only in DEV_MODE)
     */
    private void resetDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute("DROP TABLE IF EXISTS activities");
            System.out.println("⚠️  Old 'activities' table dropped (DEV_MODE active).");
            createTableIfNotExists();

        } catch (SQLException e) {
            System.out.println("❌ Error resetting database: " + e.getMessage());
        }
    }

    /**
     * Creates the activities table if it doesn't exist
     */
    private void createTableIfNotExists() {
        String sql = """
            CREATE TABLE IF NOT EXISTS activities (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                date TEXT,
                activityType TEXT,
                name TEXT,
                quantity REAL,
                emission REAL
            );
        """;

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("✅ Table 'activities' ready!");

        } catch (SQLException e) {
            System.out.println("❌ Error creating table: " + e.getMessage());
        }
    }

    /**
     * Inserts a new activity record into the database
     */
    public void insertActivity(String date, String type, String name, double qty, double emission) {
        String sql = "INSERT INTO activities(date, activityType, name, quantity, emission) VALUES(?,?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, date);
            pstmt.setString(2, type);
            pstmt.setString(3, name);
            pstmt.setDouble(4, qty);
            pstmt.setDouble(5, emission);
            pstmt.executeUpdate();
            System.out.println("✅ Activity inserted successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Insert failed: " + e.getMessage());
        }
    }

    /**
     * Fetches all activities as a list of string arrays
     */
    public List<String[]> getAllActivities() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT date, activityType, name, quantity, emission FROM activities";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("date"),
                    rs.getString("activityType"),
                    rs.getString("name"),
                    rs.getString("quantity"),
                    rs.getString("emission")
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Fetch failed: " + e.getMessage());
        }

        return list;
    }
}
