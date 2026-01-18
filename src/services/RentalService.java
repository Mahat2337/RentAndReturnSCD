package services;

import models.*;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RentalService {
    private ArrayList<Item> items;
    private final String FILE = "items.dat";

    public RentalService() {
        load();
    }

    public void addItem(String name, String category, double price) {
        items.add(new Item(name, category, price));
        save();
    }

    public void listItems() {
        if (items.isEmpty()) {
            System.out.println("No items available yet.");
            return;
        }

        System.out.println("\nAvailable Items:");
        for (Item i : items) {
            if (i.isAvailable()) {
                System.out.println(i.getName() + " | " +
                                   i.getCategory() + " | $" +
                                   i.getPrice());
            }
        }
    }

    public void rentItem(User user, String name, LocalDate start, LocalDate end) {
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name) && i.isAvailable()) {
                if (user.deductMoney(i.getPrice())) {
                    i.rent();
                    user.addBooking(new Booking(i, start, end));
                    save();
                    System.out.println("Item rented successfully.");
                    return;
                } else {
                    System.out.println("Not enough balance.");
                    return;
                }
            }
        }
        System.out.println("Item not available.");
    }

    private void save() {
        try (ObjectOutputStream o =
                     new ObjectOutputStream(new FileOutputStream(FILE))) {
            o.writeObject(items);
        } catch (Exception ignored) {}
    }

    private void load() {
        try (ObjectInputStream i =
                     new ObjectInputStream(new FileInputStream(FILE))) {
            items = (ArrayList<Item>) i.readObject();
        } catch (Exception e) {
            items = new ArrayList<>();
        }
    }
}
