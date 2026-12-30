package gui;

import Code.UserStore;
import java.awt.Color;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.*;

public class Register extends JFrame {

    private static final Color ORANGE = new Color(242, 145, 13);

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final JPasswordField confirmField = new JPasswordField(15);
    private final UserStore users = new UserStore();

    public Register() {
        super("Straw Hat Baratie - Register");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton createButton = button("Register");
        JButton backButton = button("Back to login");
        createButton.addActionListener(e -> register());
        backButton.addActionListener(e -> backToLogin());

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));
        panel.setBackground(Color.WHITE);
        panel.add(new JLabel("Username"));
        panel.add(usernameField);
        panel.add(new JLabel("Password"));
        panel.add(passwordField);
        panel.add(new JLabel("Confirm password"));
        panel.add(confirmField);
        panel.add(createButton);
        panel.add(backButton);

        add(panel);
        getRootPane().setDefaultButton(createButton);
        pack();
        setLocationRelativeTo(null);
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(ORANGE);
        b.setForeground(Color.WHITE);
        return b;
    }

    private void register() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if (!username.matches("[A-Za-z0-9_]{3,20}")) {
            JOptionPane.showMessageDialog(this, "Username: 3-20 letters, numbers or _");
        } else if (password.length() < 4) {
            JOptionPane.showMessageDialog(this, "Password needs at least 4 characters.");
        } else if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.");
        } else {
            try {
                if (users.register(username, password)) {
                    JOptionPane.showMessageDialog(this, "Account created. Please log in.");
                    backToLogin();
                } else {
                    JOptionPane.showMessageDialog(this, "That username is taken.");
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Could not save to users.txt");
            }
        }
    }

    private void backToLogin() {
        new Login().setVisible(true);
        dispose();
    }
}
