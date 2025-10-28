package main.gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import main.utils.DatabaseHandler;

public class EcoLifeFrame extends JFrame {

    private JTextField nameField, qtyField;
    private JComboBox<String> typeCombo;
    private JTextArea output;
    private DatabaseHandler dbHandler;
    private JProgressBar ecoBar;

    // Constructor
    public EcoLifeFrame() {
        // Initialize Database
        dbHandler = new DatabaseHandler();

        // 🔹 Window setup
        setTitle("EcoLife - Smart Carbon Analyzer");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 🔹 Title label
        JLabel title = new JLabel("🌍 EcoLife - Smart Carbon Analyzer", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // 🔹 Input section
        JPanel center = new JPanel(new GridLayout(3, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        center.add(new JLabel("Activity Type:"));
        typeCombo = new JComboBox<>(new String[]{"Transport", "Food", "Energy"});
        center.add(typeCombo);
        center.add(new JLabel("Name:"));
        nameField = new JTextField();
        center.add(nameField);
        center.add(new JLabel("Quantity:"));
        qtyField = new JTextField();
        center.add(qtyField);
        add(center, BorderLayout.CENTER);

        // 🔹 Buttons section
        JPanel bottom = new JPanel();
        JButton addBtn = new JButton("➕ Add Activity");
        JButton showBtn = new JButton("📊 Show Report");
        bottom.add(addBtn);
        bottom.add(showBtn);
        add(bottom, BorderLayout.SOUTH);

        // 🔹 Output area (right side)
        output = new JTextArea();
        output.setEditable(false);
        output.setBorder(new LineBorder(Color.GRAY, 1));
        add(new JScrollPane(output), BorderLayout.EAST);

        // 🔹 EcoScore Progress Bar
        ecoBar = new JProgressBar(0, 100);
        ecoBar.setStringPainted(true);
        ecoBar.setValue(100);
        ecoBar.setString("EcoScore: 100/100");
        ecoBar.setForeground(Color.GREEN);
        ecoBar.setBorder(new LineBorder(Color.DARK_GRAY, 1));
        add(ecoBar, BorderLayout.PAGE_START);

        // 🔹 Button Listeners
        addBtn.addActionListener(e -> addActivity());
        showBtn.addActionListener(e -> showReport());

        // Start visible
        setVisible(true);
    }

    // ➕ Add activity
    private void addActivity() {
        try {
            String type = (String) typeCombo.getSelectedItem();
            String name = nameField.getText().trim();
            double qty = Double.parseDouble(qtyField.getText());

            // Emission factors (kg CO₂ per unit)
            double factor = switch (type) {
                case "Transport" -> 0.12;
                case "Food" -> 7;
                case "Energy" -> 0.85;
                default -> 0;
            };

            double emission = qty * factor;
            dbHandler.insertActivity(LocalDate.now().toString(), type, name, qty, emission);

            JOptionPane.showMessageDialog(this, "✅ Activity added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear input fields
            nameField.setText("");
            qtyField.setText("");

            // Update EcoScore after adding
            updateEcoScore();

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "❌ Quantity must be a valid number.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Invalid input! Please check your values.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 📊 Show all records
    private void showReport() {
        var list = dbHandler.getAllActivities();
        StringBuilder sb = new StringBuilder("Date | Type | Name | Qty | Emission\n");
        sb.append("---------------------------------------------------\n");

        for (var row : list) {
            sb.append(String.join(" | ", row)).append("\n");
        }

        output.setText(sb.toString());

        // Update EcoScore whenever report is viewed
        updateEcoScore();
    }

    // 🌿 Update EcoScore Progress Bar
    private void updateEcoScore() {
        try {
            var activities = dbHandler.getAllActivities();

            double totalEmission = 0.0;

            for (String[] act : activities) {
                try {
                    totalEmission += Double.parseDouble(act[4]);
                } catch (Exception e) {
                    System.out.println("Error parsing emission value: " + e.getMessage());
                }
            }

            // ✅ Compute EcoScore (limit between 0 and 100)
            double score = 100 - (totalEmission / 200) * 100;
            if (score < 0) score = 0;
            if (score > 100) score = 100;

            // ✅ Update progress bar visually
            ecoBar.setValue((int) score);
            ecoBar.setString("EcoScore: " + String.format("%.2f", score) + "/100");

            // ✅ Change color based on score
            if (score > 80) ecoBar.setForeground(Color.GREEN);
            else if (score > 50) ecoBar.setForeground(Color.ORANGE);
            else ecoBar.setForeground(Color.RED);

            ecoBar.repaint();
            revalidate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // 🚀 Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(EcoLifeFrame::new);
    }
}
