package hospitality_mgmt;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

public class HotelGUI extends JFrame {
    private Connection conn;
    private HotelDAO hotelDAO;
    private JTextArea outputArea;

    public HotelGUI(Connection conn) {
        this.conn = conn;
        this.hotelDAO = new HotelDAO(conn);

        setTitle("Hotel Management");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        JTextField nameField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField amenitiesField = new JTextField();

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Location:"));
        inputPanel.add(locationField);
        inputPanel.add(new JLabel("Amenities:"));
        inputPanel.add(amenitiesField);

        JButton addButton = new JButton("Add Hotel");
        addButton.addActionListener(e -> {
            try {
                hotelDAO.addHotel(nameField.getText(), locationField.getText(), amenitiesField.getText());
                outputArea.setText("Hotel added successfully.\n");
                showHotels();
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

        showHotels();
        setVisible(true);
    }

    private void showHotels() {
        try {
            List<String> hotels = hotelDAO.getAllHotels();
            outputArea.append("\nAll Hotels:\n");
            for (String h : hotels) {
                outputArea.append(h + "\n");
            }
        } catch (Exception e) {
            outputArea.append("\nError retrieving hotels: " + e.getMessage());
        }
    }
}