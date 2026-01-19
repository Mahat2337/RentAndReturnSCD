package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTables() {
        String usersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT, " +
                "email TEXT UNIQUE, " +
                "password TEXT, " +
                "isAdmin INTEGER" +
                ");";

        String itemsTable = "CREATE TABLE IF NOT EXISTS items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT, " +
                "category TEXT, " +
                "price REAL, " +
                "available INTEGER" +
                ");";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(usersTable);
            stmt.execute(itemsTable);

            System.out.println("Tables Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
