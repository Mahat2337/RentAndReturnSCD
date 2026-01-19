package gui;

import javax.swing.*;
import java.awt.*;
import services.UserService;
import theme.DarkTheme;

public class SignupFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    public SignupFrame() {

        DarkTheme.applyDarkTheme();

        setTitle("Create Account");
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(25, 25, 25));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        JLabel title = new JLabel("Create Account");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel nameLbl = new JLabel("Name");
        nameLbl.setForeground(Color.WHITE);
        JTextField nameField = new JTextField(18);

        JLabel emailLbl = new JLabel("Email");
        emailLbl.setForeground(Color.WHITE);
        JTextField emailField = new JTextField(18);

        JLabel passLbl = new JLabel("Password");
        passLbl.setForeground(Color.WHITE);
        JPasswordField passField = new JPasswordField(18);

        JButton signupBtn = new JButton("Sign up");
        stylizeButton(signupBtn);

        gc.insets = new Insets(10, 10, 10, 10);

        gc.gridy = 0;
        panel.add(title, gc);

        gc.gridy++;
        panel.add(nameLbl, gc);
        gc.gridy++;
        panel.add(nameField, gc);

        gc.gridy++;
        panel.add(emailLbl, gc);
        gc.gridy++;
        panel.add(emailField, gc);

        gc.gridy++;
        panel.add(passLbl, gc);
        gc.gridy++;
        panel.add(passField, gc);

        gc.gridy++;
        panel.add(signupBtn, gc);

        add(panel);

        UserService userService = new UserService();

        signupBtn.addActionListener(e -> {
            userService.signup(
                    nameField.getText(),
                    emailField.getText(),
                    new String(passField.getPassword())
            );
            JOptionPane.showMessageDialog(null, "Signup Successful!");
            dispose();
            new LoginFrame();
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
