package services;

import database.Database;
import models.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalService {

    public void addItem(String name, String category, double price) {
        String sql = "INSERT INTO items(name,category,price,available) VALUES(?,?,?,1)";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setDouble(3, price);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean removeItem(String name) {
        String sql = "DELETE FROM items WHERE name=?";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Item> listItems() {
        List<Item> itemList = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE available=1";
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                itemList.add(new Item(
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Also print for console
        System.out.println("\nAvailable Items:");
        for (Item i : itemList) {
            System.out.println(i.getName() + " | " + i.getCategory() + " | $" + i.getPrice());
        }

        return itemList;
    }

    public void rentItem(User user, String name, LocalDate start, LocalDate end) {
        String checkSql = "SELECT * FROM items WHERE name=? AND available=1";
        String updateSql = "UPDATE items SET available=0 WHERE name=?";
        try (Connection conn = Database.connect();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setString(1, name);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                double price = rs.getDouble("price");
                if (user.deductMoney(price)) {
                    try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                        updateStmt.setString(1, name);
                        updateStmt.executeUpdate();
                        user.addBooking(new Booking(new Item(name, rs.getString("category"), price), start, end));
                        System.out.println("Item rented successfully.");
                    }
                } else {
                    System.out.println("Not enough balance.");
                }
            } else {
                System.out.println("Item not available.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
