package main;

import models.User;
import services.*;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        RentalService rentalService = new RentalService();
        AdminService adminService = new AdminService(rentalService);

        System.out.println("1. Signup");
        System.out.println("2. Login");
        System.out.print("Choose: ");
        int firstChoice = sc.nextInt();
        sc.nextLine();

        if (firstChoice == 1) {
            System.out.print("Name: ");
            String n = sc.nextLine();
            System.out.print("Email: ");
            String e = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();
            userService.signup(n, e, p);
            System.out.println("Signup successful. Please login.");
        }

        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        User user = userService.login(email, pass);
        if (user == null) {
            System.out.println("Invalid login.");
            sc.close();
            return;
        }

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. List Items");
            System.out.println("2. Rent Item");
            System.out.println("3. Add Money");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            if (user.isAdmin()) {
                System.out.println("6. Add Item (Admin)");
            }
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> rentalService.listItems();

                case 2 -> {
                    System.out.print("Item name: ");
                    String item = sc.nextLine();
                    rentalService.rentItem(user, item,
                            LocalDate.now(), LocalDate.now());
                }

                case 3 -> {
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    user.addMoney(amt);
                    System.out.println("Balance: $" + user.getWallet());
                }

                case 4 -> user.getBookings()
                        .forEach(b -> System.out.println(b.summary()));

                case 6 -> {
                    if (user.isAdmin()) {
                        System.out.print("Item name: ");
                        String n = sc.nextLine();
                        System.out.print("Category: ");
                        String c = sc.nextLine();
                        System.out.print("Price: ");
                        double p = sc.nextDouble();
                        sc.nextLine();
                        adminService.addItem(n, c, p);
                    }
                }

                case 5 -> {
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
