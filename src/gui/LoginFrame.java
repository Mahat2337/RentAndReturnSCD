package gui;

import javax.swing.*;
import java.awt.*;
import models.User;
import services.*;
import theme.DarkTheme;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    public LoginFrame() {

        DarkTheme.applyDarkTheme();

        setTitle("Rent & Return - Login");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(25, 25, 25));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        JLabel title = new JLabel("Rent & Return");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel emailLbl = new JLabel("Email");
        emailLbl.setForeground(Color.WHITE);

        JTextField emailField = new JTextField(18);

        JLabel passLbl = new JLabel("Password");
        passLbl.setForeground(Color.WHITE);

        JPasswordField passField = new JPasswordField(18);

        JButton loginBtn = new JButton("Login");
        stylizeButton(loginBtn);

        JButton signupBtn = new JButton("Create Account");
        stylizeButton(signupBtn);

        // Layout setup
        gc.insets = new Insets(10, 10, 10, 10);
        gc.gridx = 0; gc.gridy = 0;
        panel.add(title, gc);

        gc.gridy++;
        panel.add(emailLbl, gc);

        gc.gridy++;
        panel.add(emailField, gc);

        gc.gridy++;
        panel.add(passLbl, gc);

        gc.gridy++;
        panel.add(passField, gc);

        gc.gridy++;
        panel.add(loginBtn, gc);

        gc.gridy++;
        panel.add(signupBtn, gc);

        add(panel);

        UserService userService = new UserService();
        RentalService rentalService = new RentalService();
        AdminService adminService = new AdminService(rentalService);

        // Login action
        loginBtn.addActionListener(e -> {
            User user = userService.login(
                    emailField.getText(),
                    new String(passField.getPassword())
            );

            if (user != null) {
                dispose();
                new DashboardFrame(user, rentalService, adminService);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Login");
            }
        });

        signupBtn.addActionListener(e -> {
            dispose();
            new SignupFrame();
        });

        setVisible(true);
    }

    private void stylizeButton(JButton btn) {
        btn.setBackground(new Color(50, 50, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(120, 120, 120)));
        btn.setPreferredSize(new Dimension(160, 30));
    }
}
