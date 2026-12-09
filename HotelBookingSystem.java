import javax.swing.*;
import java.awt.*;

public class HotelBookingSystem extends JFrame {

    private JTextField nameField, phoneField, nightsField;
    private JComboBox<String> roomBox;
    private JCheckBox breakfastBox, spaBox, flightBox;
    private JTextArea billArea;

    public HotelBookingSystem() {

        setTitle("Hotel Room Booking and Billing System");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("HOTEL ROOM BOOKING SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(new Color(25, 70, 120));

        add(heading, BorderLayout.NORTH);

        nameField = new JTextField();
        phoneField = new JTextField();
        nightsField = new JTextField();

        roomBox = new JComboBox<>(new String[]{
            "Standard - 1500",
            "Deluxe - 2500",
            "Suite - 4000"
        });

        breakfastBox = new JCheckBox("Breakfast - 300");
        spaBox = new JCheckBox("Spa - 1000");
        flightBox = new JCheckBox("Flight Booking - 2500");

        billArea = new JTextArea(10, 30);
        billArea.setEditable(false);

        JButton bookButton = new JButton("Calculate Bill");
        JButton clearButton = new JButton("Clear");

        panel.add(new JLabel("Guest Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        panel.add(new JLabel("Room Category:"));
        panel.add(roomBox);

        panel.add(new JLabel("Number of Nights:"));
        panel.add(nightsField);

        panel.add(new JLabel("Additional Services:"));
        panel.add(new JLabel(""));

        panel.add(breakfastBox);
        panel.add(spaBox);

        panel.add(flightBox);
        panel.add(new JLabel(""));

        panel.add(bookButton);
        panel.add(clearButton);

        add(panel, BorderLayout.CENTER);
        add(new JScrollPane(billArea), BorderLayout.SOUTH);

        bookButton.addActionListener(e -> calculateBill());
        clearButton.addActionListener(e -> clearFields());

    }

    private void calculateBill() {

        try {

            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter guest details.");
                return;
            }

            int nights = Integer.parseInt(nightsField.getText());

            if (nights <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid number of nights.");
                return;
            }

            String room = (String) roomBox.getSelectedItem();
            int roomPrice = Integer.parseInt(
                room.substring(room.lastIndexOf("-") + 1).trim()
            );

            int roomTotal = roomPrice * nights;
            int serviceTotal = 0;

            StringBuilder services = new StringBuilder();

            if (breakfastBox.isSelected()) {
                serviceTotal += 300 * nights;
                services.append("Breakfast: Rs. ")
                        .append(300 * nights).append("\n");
            }

            if (spaBox.isSelected()) {
                serviceTotal += 1000;
                services.append("Spa: Rs. 1000\n");
            }

            if (flightBox.isSelected()) {
                serviceTotal += 2500;
                services.append("Flight Booking: Rs. 2500\n");
            }

            int total = roomTotal + serviceTotal;

            billArea.setText(
                "========== HOTEL BILL ==========\n\n" +
                "Guest Name: " + name + "\n" +
                "Phone: " + phone + "\n" +
                "Room: " + room + "\n" +
                "Nights: " + nights + "\n\n" +
                "Room Charges: Rs. " + roomTotal + "\n" +
                "Additional Services:\n" +
                services +
                "\nTotal Amount: Rs. " + total +
                "\n\n================================"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Please enter a valid number of nights.");

        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        nightsField.setText("");
        roomBox.setSelectedIndex(0);
        breakfastBox.setSelected(false);
        spaBox.setSelected(false);
        flightBox.setSelected(false);
        billArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HotelBookingSystem().setVisible(true);
        });
    }
}
