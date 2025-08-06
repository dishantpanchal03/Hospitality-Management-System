package hospitality_mgmt;

import java.sql.*;
import java.util.*;

public class HotelDAO {
    private Connection conn;

    public HotelDAO(Connection conn) {
        this.conn = conn;
    }

    public void addHotel(String name, String location, String amenities) throws SQLException {
        String sql = "INSERT INTO Hotels (name, location, amenities) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, location);
            stmt.setString(3, amenities);
            stmt.executeUpdate();
        }
    }

    public List<String> getAllHotels() throws SQLException {
        List<String> hotels = new ArrayList<>();
        String sql = "SELECT * FROM Hotels";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                hotels.add("Hotel ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Location: " + rs.getString("location") + ", Amenities: " + rs.getString("amenities"));
            }
        }
        return hotels;
    }
}
