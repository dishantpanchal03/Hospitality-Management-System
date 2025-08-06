package hospitality_mgmt;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.sql.Connection;

public class ReservationGUI extends JFrame {
    private Connection conn;
    private ReservationDAO reservationDAO;
    private JTextArea outputArea;

    public ReservationGUI(Connection conn) {
        this.conn = conn;
        this.reservationDAO = new ReservationDAO(conn);

        setTitle("Reservation Management");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        JTextField guestIdField = new JTextField();
        JTextField roomIdField = new JTextField();
        JTextField checkInField = new JTextField("yyyy-mm-dd");
        JTextField checkOutField = new JTextField("yyyy-mm-dd");

        inputPanel.add(new JLabel("Guest ID:"));
        inputPanel.add(guestIdField);
        inputPanel.add(new JLabel("Room ID:"));
        inputPanel.add(roomIdField);
        inputPanel.add(new JLabel("Check-in Date:"));
        inputPanel.add(checkInField);
        inputPanel.add(new JLabel("Check-out Date:"));
        inputPanel.add(checkOutField);

        JButton addButton = new JButton("Add Reservation");
        addButton.addActionListener(e -> {
            try {
                int guestId = Integer.parseInt(guestIdField.getText());
                int roomId = Integer.parseInt(roomIdField.getText());
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date checkIn = sdf.parse(checkInField.getText());
                Date checkOut = sdf.parse(checkOutField.getText());
                reservationDAO.addReservation(guestId, roomId, checkIn, checkOut);
                outputArea.setText("Reservation added successfully.\n");
                showReservations();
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

        showReservations();
        setVisible(true);
    }

    private void showReservations() {
        try {
            List<String> reservations = reservationDAO.getAllReservations();
            outputArea.append("\nAll Reservations:\n");
            for (String res : reservations) {
                outputArea.append(res + "\n");
            }
        } catch (Exception e) {
            outputArea.append("\nError retrieving reservations: " + e.getMessage());
        }
    }
}
