package models;

import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String email;
    private String password;
    private double wallet;
    private boolean admin;
    private ArrayList<Booking> bookings;

    public User(String name, String email, String password, boolean admin) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.admin = admin;
        this.wallet = 0;
        this.bookings = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isAdmin() { return admin; }
    public double getWallet() { return wallet; }
    public ArrayList<Booking> getBookings() { return bookings; }

    public boolean checkPassword(String pass) {
        return password.equals(pass);
    }

    public void addMoney(double amount) {
        wallet += amount;
    }

    public boolean deductMoney(double amount) {
        if (wallet >= amount) {
            wallet -= amount;
            return true;
        }
        return false;
    }

    public void addBooking(Booking b) {
        bookings.add(b);
    }
}
