package hospitality_mgmt;

import java.sql.*;
import java.util.*;

public class RoomDAO {
    private Connection conn;

    public RoomDAO(Connection conn) {
        this.conn = conn;
    }

    public void addRoom(int hotelId, String roomNumber, String type, double price, String status) throws SQLException {
        String sql = "INSERT INTO Rooms (hotel_id, room_number, type, price, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, hotelId);
            stmt.setString(2, roomNumber);
            stmt.setString(3, type);
            stmt.setDouble(4, price);
            stmt.setString(5, status);
            stmt.executeUpdate();
        }
    }

    public List<String> getAllRooms() throws SQLException {
        List<String> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add("Room ID: " + rs.getInt("id") + ", Hotel ID: " + rs.getInt("hotel_id") + ", Number: " + rs.getString("room_number") + ", Type: " + rs.getString("type") + ", Price: " + rs.getDouble("price") + ", Status: " + rs.getString("status"));
            }
        }
        return rooms;
    }
}