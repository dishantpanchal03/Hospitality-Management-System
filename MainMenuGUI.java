package hospitality_mgmt;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;

public class MainMenuGUI extends JFrame {
    private Connection conn;

    public MainMenuGUI(Connection conn) {
        this.conn = conn;
        setTitle("Hospitality Management System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton hotelBtn = new JButton("Manage Hotels");
        hotelBtn.addActionListener(e -> new HotelGUI(conn));

        JButton roomBtn = new JButton("Manage Rooms");
        roomBtn.addActionListener(e -> new RoomGUI(conn));

        JButton guestBtn = new JButton("Manage Guests");
        guestBtn.addActionListener(e -> new GuestGUI(conn));

        JButton reservationBtn = new JButton("Manage Reservations");
        reservationBtn.addActionListener(e -> new ReservationGUI(conn));

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.add(hotelBtn);
        panel.add(roomBtn);
        panel.add(guestBtn);
        panel.add(reservationBtn);

        add(panel);
        setVisible(true);
    }
}
