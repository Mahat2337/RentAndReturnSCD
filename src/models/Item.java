package models;

import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String category;
    private double price;
    private boolean available;

    public Item(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.available = true;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void rent() { available = false; }
    public void returned() { available = true; }
}
