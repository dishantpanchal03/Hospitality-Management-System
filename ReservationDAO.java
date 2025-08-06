package hospitality_mgmt;

import java.sql.*;
import java.util.*;
import java.util.Date;

public class ReservationDAO {
    private Connection conn;

    public ReservationDAO(Connection conn) {
        this.conn = conn;
    }

    public void addReservation(int guestId, int roomId, Date checkIn, Date checkOut) throws SQLException {
        String sql = "INSERT INTO Reservations (guest_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, guestId);
            stmt.setInt(2, roomId);
            stmt.setDate(3, new java.sql.Date(checkIn.getTime()));
            stmt.setDate(4, new java.sql.Date(checkOut.getTime()));
            stmt.executeUpdate();
        }
    }

    public List<String> getAllReservations() throws SQLException {
        List<String> reservations = new ArrayList<>();
        String sql = "SELECT R.id, G.name AS guest, Ro.room_number, R.check_in, R.check_out FROM Reservations R JOIN Guests G ON R.guest_id = G.id JOIN Rooms Ro ON R.room_id = Ro.id";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                reservations.add("Reservation ID: " + rs.getInt("id") + ", Guest: " + rs.getString("guest") + ", Room: " + rs.getString("room_number") + ", Check-in: " + rs.getDate("check_in") + ", Check-out: " + rs.getDate("check_out"));
            }
        }
        return reservations;
    }
}

