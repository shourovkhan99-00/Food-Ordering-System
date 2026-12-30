package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.swing.*;

public class Profile extends JFrame {

    private static final Color ORANGE = new Color(242, 145, 13);
    private static final Path DETAILS = Path.of("People.txt"); // the cart reads this file

    private final JTextField addressField = new JTextField(22);
    private final JTextField contactField = new JTextField(22);

    public Profile() {
        super("Straw Hat Baratie - Profile");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel picture = new JLabel(new ImageIcon(getClass().getResource("/gui/img/profilebig.png")));
        JLabel hello = label("Hello,", new Font("Segoe UI", Font.BOLD, 24), Color.BLACK);
        JLabel username = label(Login.currentUser, new Font("Segoe UI", Font.BOLD, 20), ORANGE);

        JButton saveButton = new JButton("Save & Continue");
        saveButton.setBackground(ORANGE);
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> save());

        // picture, greeting and name, one below the other
        JPanel top = new JPanel(new GridLayout(0, 1));
        top.setOpaque(false);
        top.add(hello);
        top.add(username);

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 8));
        form.setOpaque(false);
        form.add(new JLabel("Address"));
        form.add(addressField);
        form.add(new JLabel("Contact No."));
        form.add(contactField);
        form.add(saveButton);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(Color.WHITE);
        picture.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(picture);
        panel.add(Box.createVerticalStrut(10));
        panel.add(top);
        panel.add(Box.createVerticalStrut(20));
        panel.add(form);

        add(panel);
        getRootPane().setDefaultButton(saveButton);
        loadSavedDetails();
        pack();
        setLocationRelativeTo(null);
    }

    private JLabel label(String text, Font font, Color color) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(font);
        l.setForeground(color);
        return l;
    }

    // Fill the boxes again if the saved details belong to this user
    private void loadSavedDetails() {
        try {
            if (!Files.exists(DETAILS)) {
                return;
            }
            List<String> lines = Files.readAllLines(DETAILS);
            if (lines.size() >= 3 && lines.get(0).equals("Name: " + Login.currentUser)) {
                addressField.setText(lines.get(1).replace("Address: ", ""));
                contactField.setText(lines.get(2).replace("Contact No: ", ""));
            }
        } catch (IOException e) {
            // leave the boxes empty
        }
    }

    private void save() {
        String address = addressField.getText().trim();
        String contact = contactField.getText().trim();

        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your address.");
            return;
        }
        if (!contact.matches("\\+?[0-9]{6,15}")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid contact number (digits only).");
            return;
        }
        try {
            Files.write(DETAILS, List.of("Name: " + Login.currentUser,
                    "Address: " + address,
                    "Contact No: " + contact));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Could not save your details.");
            return;
        }
        Menu menu = new Menu();
        menu.nameLabel.setText(Login.currentUser);
        menu.setVisible(true);
        dispose();
    }
}
