package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private static final String DB_URL = "jdbc:sqlite:rentreturn.db";

    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL);
            System.out.println("Connected to SQLite");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
