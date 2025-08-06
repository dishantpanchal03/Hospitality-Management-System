package hospitality_mgmt;

import java.sql.*;
import java.util.*;

public class GuestDAO {
    private Connection conn;

    public GuestDAO(Connection conn) {
        this.conn = conn;
    }

    public void addGuest(String name, String email, String phone) throws SQLException {
        String sql = "INSERT INTO Guests (name, email, phone) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.executeUpdate();
        }
    }

    public List<String> getAllGuests() throws SQLException {
        List<String> guests = new ArrayList<>();
        String sql = "SELECT * FROM Guests";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                guests.add("Guest ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Email: " + rs.getString("email") + ", Phone: " + rs.getString("phone"));
            }
        }
        return guests;
    }
}
