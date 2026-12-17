package service;

import connection.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChangesDB {

    // ================= INSERT FLIGHT CHANGE =================
    public boolean insertChange(int flightId, String message) {

        String sql = "INSERT INTO changes (flight_id, message) VALUES (?, ?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, flightId);
            ps.setString(2, message);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET CHANGES FOR PASSENGER =================
    public List<String> getChangesForPassenger(int passengerId) {

        List<String> messages = new ArrayList<>();

        String sql =
            "SELECT c.message " +
            "FROM changes c " +
            "JOIN boarding_pass bp ON c.flight_id = bp.flight_id " +
            "WHERE bp.passenger_id = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                messages.add(rs.getString("message"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return messages;
    }
}
