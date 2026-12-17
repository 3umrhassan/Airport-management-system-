package service;

import connection.DB;
import model.*;
import java.sql.*;
import java.util.*;

public class TerminalDB {

    public boolean insertTerminal(Terminal t) {
        String sql = "INSERT INTO terminal (terminal_id, name) VALUES (?, ?)";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getTerminalId());
            ps.setString(2, t.getName().toLowerCase());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Terminal getTerminalById(int id) {
        String sql = "SELECT * FROM terminal WHERE terminal_id = ?";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                String name = rs.getString("name").toLowerCase();

                if (name.equals("domestic"))
                    return DomesticTerminalFactory.getInstance().createTerminal(name, id);
                if (name.equals("international"))
                    return InternationalTerminalFactory.getInstance().createTerminal(name, id);
                if (name.equals("cargo"))
                    return CargoTerminalFactory.getInstance().createTerminal(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Terminal getTerminalByType(String type) {

        type = type.trim().toLowerCase(); // Normalize

        String sql = "SELECT * FROM terminal WHERE LOWER(name) = ? LIMIT 1";

        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("terminal_id");
                String name = rs.getString("name");

                switch (type) {
                    case "domestic":
                        return DomesticTerminalFactory.getInstance().createTerminal(name, id);

                    case "international":
                        return InternationalTerminalFactory.getInstance().createTerminal(name, id);

                    case "cargo":
                        return CargoTerminalFactory.getInstance().createTerminal(name, id);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Not found
    }

    public List<Terminal> getAllTerminals() {

        List<Terminal> list = new ArrayList<>();
        String sql = "SELECT * FROM terminal";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("terminal_id");
                String name = rs.getString("name").toLowerCase();

                if (name.equals("domestic"))
                    list.add(new DomesticTerminal(name, id));
                else if (name.equals("international"))
                    list.add(new InternationalTerminal(name, id));
                else
                    list.add(new CargoTerminal(name, id));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
