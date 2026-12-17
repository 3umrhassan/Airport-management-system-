package service;

import connection.DB;
import model.Passenger;
import java.sql.*;


public class PassengerDB {

    public Passenger login(String ssn) {

        String sql = "SELECT * FROM passenger WHERE social_security_no = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ssn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Passenger p = new Passenger();
                p.setPassengerId(rs.getInt("passenger_id"));
                p.setName(rs.getString("name"));
                return p;
            }

        } catch (Exception e) { e.printStackTrace(); }

        return null;
    }

    public boolean addPassenger(Passenger p) {

        String sql = "INSERT INTO passenger (name, social_security_no) VALUES (?,?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getSsn());

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }

        return false;
    }

    public Passenger getPassengerBySSN(String ssn) {

        String sql = "SELECT * FROM passenger WHERE social_security_no = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ssn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Passenger p = new Passenger();
                p.setPassengerId(rs.getInt("passenger_id"));
                p.setName(rs.getString("name"));
                p.setSsn(rs.getString("social_security_no"));

                return p;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    

}
