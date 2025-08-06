package hospitality_mgmt;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class RoomGUI extends JFrame {
    private Connection conn;
    private RoomDAO roomDAO;
    private JTextArea outputArea;

    public RoomGUI(Connection conn) {
        this.conn = conn;
        this.roomDAO = new RoomDAO(conn);

        setTitle("Room Management");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        JTextField hotelIdField = new JTextField();
        JTextField roomNumberField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField statusField = new JTextField();

        inputPanel.add(new JLabel("Hotel ID:"));
        inputPanel.add(hotelIdField);
        inputPanel.add(new JLabel("Room Number:"));
        inputPanel.add(roomNumberField);
        inputPanel.add(new JLabel("Type:"));
        inputPanel.add(typeField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Status:"));
        inputPanel.add(statusField);

        JButton addButton = new JButton("Add Room");
        addButton.addActionListener(e -> {
            try {
                int hotelId = Integer.parseInt(hotelIdField.getText());
                String roomNumber = roomNumberField.getText();
                String type = typeField.getText();
                double price = Double.parseDouble(priceField.getText());
                String status = statusField.getText();

                roomDAO.addRoom(hotelId, roomNumber, type, price, status);
                outputArea.setText("Room added successfully.\n");
                showRooms();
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

        showRooms();
        setVisible(true);
    }

    private void showRooms() {
        try {
            List<String> rooms = roomDAO.getAllRooms();
            outputArea.append("\nAll Rooms:\n");
            for (String r : rooms) {
                outputArea.append(r + "\n");
            }
        } catch (Exception e) {
            outputArea.append("\nError retrieving rooms: " + e.getMessage());
        }
    }
}
