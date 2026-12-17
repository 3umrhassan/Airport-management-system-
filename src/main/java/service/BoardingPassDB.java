package service;

import connection.DB;
import model.BoardingPass;

import java.sql.*;
import java.util.*;

public class BoardingPassDB {

    public boolean insertBoardingPass(BoardingPass bp) {

        String sql = "INSERT INTO boarding_pass (passenger_id, flight_id, terminal_id, total_price) VALUES(?,?,?,?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bp.getPassengerId());
            ps.setInt(2, bp.getFlightId());
            ps.setInt(3, bp.getTerminalId());
            ps.setDouble(4, bp.getTotalPrice());

            int rows = ps.executeUpdate();

            System.out.println("BoardingPass Insert → rows affected = " + rows);

            return rows > 0;

        } catch (Exception e) { 
            e.printStackTrace();
            return false;
        }
    }

    public List<BoardingPass> getByPassenger(int passengerId) {

        List<BoardingPass> list = new ArrayList<>();

        String sql = "SELECT * FROM boarding_pass WHERE passenger_id=?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                BoardingPass bp = new BoardingPass();
                bp.setBoardingPassId(rs.getInt("boarding_pass_id"));
                bp.setPassengerId(rs.getInt("passenger_id"));
                bp.setFlightId(rs.getInt("flight_id"));
                bp.setTerminalId(rs.getInt("terminal_id"));
                bp.setTotalPrice(rs.getDouble("total_price"));

                list.add(bp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
