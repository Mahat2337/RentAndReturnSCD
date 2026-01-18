package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;

    private Item item;
    private LocalDate start;
    private LocalDate end;
    private boolean returned;

    public Booking(Item item, LocalDate start, LocalDate end) {
        this.item = item;
        this.start = start;
        this.end = end;
        this.returned = false;
    }

    public Item getItem() { return item; }
    public boolean isReturned() { return returned; }

    public void markReturned() {
        returned = true;
        item.returned();
    }

    public String summary() {
        return item.getName() + " | " + start + " to " + end + " | " +
               (returned ? "Returned" : "Active");
    }
}
