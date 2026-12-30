package gui;

import Code.Food;
import Code.Invoice;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class OrderDetails extends JFrame {

    public OrderDetails() {
        super("Straw Hat Baratie - Order Details");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // closing this keeps the app open

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("My Order", orderTab());
        tabs.addTab("My Details", detailsTab());

        add(tabs);
        setSize(380, 360);
        setLocationRelativeTo(null);
    }

    private JPanel orderTab() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"No.", "Food", "Price"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        Invoice invoice = new Invoice();
        int number = 1;
        for (Food food : invoice.getItems()) {
            model.addRow(new Object[]{number++, food.getName(), String.format("%.2f$", food.getPrice())});
        }

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(0).setMaxWidth(40);
        table.getColumnModel().getColumn(2).setMaxWidth(90);

        String summary = invoice.getItems().isEmpty()
                ? "You have not ordered anything yet."
                : "Total Price: " + String.format("%.2f$", invoice.calculateTotal());
        JLabel total = new JLabel(summary);
        total.setFont(new Font("Segoe UI", Font.BOLD, 15));
        total.setForeground(new Color(242, 145, 13));
        total.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(total, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel detailsTab() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        area.setMargin(new java.awt.Insets(15, 15, 15, 15));
        try {
            area.setText(String.join("\n\n", Files.readAllLines(Path.of("People.txt"))));
        } catch (IOException e) {
            area.setText("No details saved yet.");
        }

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        return panel;
    }
}
