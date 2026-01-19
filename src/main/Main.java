package main;

import gui.LoginFrame;
import database.DatabaseSetup;

public class Main {
    public static void main(String[] args) {
        DatabaseSetup.createTables();
        new LoginFrame();
    }
}
