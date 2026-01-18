package services;

public class AdminService {
    private RentalService rental;

    public AdminService(RentalService rental) {
        this.rental = rental;
    }

    public void addItem(String n, String c, double p) {
        rental.addItem(n, c, p);
        System.out.println("Item added.");
    }
}
