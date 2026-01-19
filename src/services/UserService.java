package services;

import database.Database;
import models.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    public UserService() {
        // Ensure admin exists
        if (getUserByEmail("admin") == null) {
            signup("Admin", "admin", "admin", true);
        }
    }

    public void signup(String name, String email, String password) {
        signup(name, email, password, false);
    }

    private void signup(String name, String email, String password, boolean isAdmin) {
        String sql = "INSERT INTO users(name,email,password,isAdmin) VALUES(?,?,?,?)";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setInt(4, isAdmin ? 1 : 0);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getInt("isAdmin") == 1
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email=?";
        try (Connection conn = Database.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getInt("isAdmin") == 1
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
