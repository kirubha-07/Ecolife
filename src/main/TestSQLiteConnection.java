package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestSQLiteConnection {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:C:/Users/Kirubhakaran/eclipse-workspace/EcoLife/src/resources/ecolife.db";

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                System.out.println("✅ Connected to SQLite successfully!");
                Statement stmt = conn.createStatement();
                stmt.execute("CREATE TABLE IF NOT EXISTS activities (id INTEGER PRIMARY KEY, name TEXT)");
                System.out.println("✅ Table 'activities' created successfully!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
