package gui;

import Code.UserStore;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.*;

public class Login extends JFrame {

    private static final Color ORANGE = new Color(242, 145, 13);

    static String currentUser = "Guest"; // who is logged in

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final UserStore users = new UserStore();

    public Login() {
        super("Straw Hat Baratie - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("STRAW HAT BARATIE", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ORANGE);

        JButton loginButton = button("Login");
        JButton registerButton = button("Create account");
        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> {
            new Register().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));
        panel.setBackground(Color.WHITE);
        panel.add(title);
        panel.add(new JLabel("Username"));
        panel.add(usernameField);
        panel.add(new JLabel("Password"));
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);
        getRootPane().setDefaultButton(loginButton); // Enter key logs in
        pack();
        setLocationRelativeTo(null);
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setBackground(ORANGE);
        b.setForeground(Color.WHITE);
        return b;
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter your username and password.");
            return;
        }
        try {
            if (users.login(username, password)) {
                currentUser = username;
                new Code.Invoice().clear(); // new order for this user
                new Profile().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong username or password.",
                        "Login failed", JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not read users.txt");
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                }
            }
        } catch (Exception e) {
            // keep the default look
        }
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
