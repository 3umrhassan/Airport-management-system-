package service;

import connection.DB;
import model.Flight;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDB {

    // ================= ADD FLIGHT =================
    public boolean addFlight(Flight f) {

        String sql = "INSERT INTO flight (source, destination, departure_time, status, terminal_id) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getSource());
            ps.setString(2, f.getDestination());
            ps.setString(3, f.getDepartureTime());
            ps.setString(4, f.getStatus());
            ps.setInt(5, f.getTerminalId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET FLIGHT BY ID =================
    public Flight getFlightById(int id) {

        String sql = "SELECT * FROM flight WHERE flight_id = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Flight f = new Flight();
                f.setFlightId(rs.getInt("flight_id"));
                f.setSource(rs.getString("source"));
                f.setDestination(rs.getString("destination"));
                f.setDepartureTime(rs.getString("departure_time"));
                f.setStatus(rs.getString("status"));
                f.setTerminalId(rs.getInt("terminal_id"));
                f.setGate(rs.getString("gate"));
                return f;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE STATUS =================
    public boolean updateFlightStatus(int id, String status) {

        String sql = "UPDATE flight SET status = ? WHERE flight_id = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= SEARCH FLIGHTS =================
    public List<Flight> searchFlights(String src, String dest) {

        List<Flight> list = new ArrayList<>();
        String sql = "SELECT * FROM flight WHERE source = ? AND destination = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, src);
            ps.setString(2, dest);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Flight f = new Flight();
                f.setFlightId(rs.getInt("flight_id"));
                f.setSource(rs.getString("source"));
                f.setDestination(rs.getString("destination"));
                f.setDepartureTime(rs.getString("departure_time"));
                f.setStatus(rs.getString("status"));
                f.setTerminalId(rs.getInt("terminal_id"));
                f.setGate(rs.getString("gate"));
                list.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= GET ALL FLIGHTS =================
    public List<Flight> getAllFlights() {

        List<Flight> list = new ArrayList<>();
        String sql = "SELECT * FROM flight";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Flight f = new Flight();
                f.setFlightId(rs.getInt("flight_id"));
                f.setSource(rs.getString("source"));
                f.setDestination(rs.getString("destination"));
                f.setDepartureTime(rs.getString("departure_time"));
                f.setStatus(rs.getString("status"));
                f.setTerminalId(rs.getInt("terminal_id"));
                f.setGate(rs.getString("gate"));
                list.add(f);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean updateFlightGate(int flightId, String gate) {
        if (flightId <= 0 || gate == null || gate.trim().isEmpty()) {
            return false;
        }
        String sql = "UPDATE flight SET gate = ? WHERE flight_id = ?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, gate.trim());
            ps.setInt(2, flightId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            // The unique (gate, departure_time) constraint rejects conflicts, including concurrent assignments.
            return false;
        }
    }
}


