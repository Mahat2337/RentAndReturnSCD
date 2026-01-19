package services;

public class AdminService {

    private RentalService rentalService;

    public AdminService(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    // Admin can add item
    public void addItem(String name, String category, double price) {
        rentalService.addItem(name, category, price);
        System.out.println("Item added successfully.");
    }

    // Admin can delete item
    public void deleteItem(String name) {
        boolean removed = rentalService.removeItem(name);
        if (removed) {
            System.out.println("Item deleted successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }
}
