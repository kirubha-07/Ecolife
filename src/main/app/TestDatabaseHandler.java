package main.app;

import main.utils.DatabaseHandler;

public class TestDatabaseHandler {
    public static void main(String[] args) {
        DatabaseHandler db = new DatabaseHandler();
        db.insertActivity("2025-10-26", "Transport", "Car", 12.5, 1.5);
        System.out.println(db.getAllActivities());
    }
}
