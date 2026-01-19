package gui;

import javax.swing.*;
import java.awt.*;
import models.User;
import services.*;
import theme.DarkTheme;

public class DashboardFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    public DashboardFrame(User user, RentalService rentalService, AdminService adminService) {

        DarkTheme.applyDarkTheme();

        setTitle("Dashboard - " + user.getName());
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(25, 25, 25));
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Welcome, " + user.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JButton listBtn = modernButton("View Items");
        JButton addItemBtn = modernButton("Add Item");
        JButton deleteBtn = modernButton("Admin: Delete Item");
        deleteBtn.setVisible(user.isAdmin());

        // Actions
        listBtn.addActionListener(e -> rentalService.listItems());

        addItemBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Item Name");
            String category = JOptionPane.showInputDialog("Category");
            String priceStr = JOptionPane.showInputDialog("Price");

            if (name != null && category != null && priceStr != null) {
                try {
                    double price = Double.parseDouble(priceStr);
                    rentalService.addItem(name, category, price);
                    JOptionPane.showMessageDialog(null, "Item Added");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid Price");
                }
            }
        });

        deleteBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Item to Delete");
            adminService.deleteItem(name);
        });

        panel.add(title);
        panel.add(listBtn);
        panel.add(addItemBtn);
        panel.add(deleteBtn);

        add(panel);
        setVisible(true);
    }

    private JButton modernButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(55, 55, 55));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
        return btn;
    }
}
