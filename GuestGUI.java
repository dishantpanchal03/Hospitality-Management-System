package hospitality_mgmt;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class GuestGUI extends JFrame {
    private Connection conn;
    private GuestDAO guestDAO;
    private JTextArea outputArea;

    public GuestGUI(Connection conn) {
        this.conn = conn;
        this.guestDAO = new GuestDAO(conn);

        setTitle("Guest Management");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);

        JButton addButton = new JButton("Add Guest");
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                String email = emailField.getText();
                String phone = phoneField.getText();
                guestDAO.addGuest(name, email, phone);
                outputArea.setText("Guest added successfully.\n");
                showGuests();
            } catch (Exception ex) {
                ex.printStackTrace();
                outputArea.setText("Error: " + ex.getMessage());
            }
        });
        inputPanel.add(addButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        showGuests();
        setVisible(true);
    }

    private void showGuests() {
        try {
            List<String> guests = guestDAO.getAllGuests();
            outputArea.append("\nAll Guests:\n");
            for (String guest : guests) {
                outputArea.append(guest + "\n");
            }
        } catch (Exception e) {
            outputArea.append("\nError retrieving guests: " + e.getMessage());
        }
    }
}
