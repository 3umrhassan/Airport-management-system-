package service;

import connection.DB;
import model.Notification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDB {

    // INSERT NOTIFICATION
    public static boolean addNotification(int passengerId, int flightId, int terminalId, String message) {

        String sql = "INSERT INTO notifications (passenger_id, flight_id, terminal_id, message) VALUES (?, ?, ?, ?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);
            ps.setInt(2, flightId);
            ps.setInt(3, terminalId);
            ps.setString(4, message);

            int rows = ps.executeUpdate();

            System.out.println("[NotificationDB] Insert rows = " + rows);

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("[NotificationDB] ERROR inserting notification:");
            e.printStackTrace();
            return false;
        }
    }

    // FETCH NOTIFICATIONS FOR PASSENGER
    public List<Notification> getNotifications(int passengerId) {

        List<Notification> list = new ArrayList<>();

        String sql = "SELECT * FROM notifications WHERE passenger_id = ? ORDER BY notification_id DESC";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Notification n = new Notification();

                n.setNotificationId(rs.getInt("notification_id"));
                n.setPassengerId(rs.getInt("passenger_id"));
                n.setFlightId(rs.getInt("flight_id"));
                n.setTerminalId(rs.getInt("terminal_id"));
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(n);
            }

        } catch (SQLException e) {
            System.out.println("[NotificationDB] ERROR selecting notifications:");
            e.printStackTrace();
        }

        return list;
    }
    public static List<Notification> getNotificationsByPassenger(int passengerId) {

        List<Notification> list = new ArrayList<>();

        String sql = "SELECT * FROM notifications WHERE passenger_id = ? ORDER BY created_at DESC";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Notification n = new Notification();
                n.setNotificationId(rs.getInt("notification_id"));
                n.setPassengerId(rs.getInt("passenger_id"));
                n.setFlightId(rs.getInt("flight_id"));
                n.setTerminalId(rs.getInt("terminal_id"));
                n.setMessage(rs.getString("message"));
                n.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
