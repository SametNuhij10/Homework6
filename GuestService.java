package Homework1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GuestService {

    public void saveGuest(Guest guest) throws SQLException {
        PreparedStatement ps = null;
        Connection con = null;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-");
            ps = con.prepareStatement("INSERT INTO guests (guest_id, guest_name, guest_lastname, guest_email) VALUES (?, ?, ?, ?)");
            ps.setString(1, guest.getGuestId());
            ps.setString(2, guest.getFirstName());
            ps.setString(3, guest.getLastName());
            ps.setString(4, guest.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
    }

    public Guest getGuestById(String guestId) throws SQLException {
        ResultSet rs = null;
        PreparedStatement ps = null;
        Connection con = null;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-");
            ps = con.prepareStatement("SELECT * FROM guests WHERE guest_id = ?");
            ps.setString(1, guestId); // Use String for guestId here
            rs = ps.executeQuery();
            if (rs.next()) {
                Guest guest = new Guest();
                guest.setGuestId(rs.getString("guest_id"));
                guest.setFirstName(rs.getString("guest_name"));
                guest.setLastName(rs.getString("guest_lastname"));
                guest.setEmail(rs.getString("guest_email"));
                return guest;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
        return null;
    }

    public List<Guest> getAllGuests() throws SQLException {
        ResultSet rs = null;
        PreparedStatement ps = null;
        Connection con = null;
        List<Guest> guests = new ArrayList<>();
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-");
            ps = con.prepareStatement("SELECT * FROM guests");
            rs = ps.executeQuery();
            while (rs.next()) {
                Guest guest = new Guest();
                guest.setGuestId(rs.getString("guest_id"));
                guest.setFirstName(rs.getString("guest_name"));
                guest.setLastName(rs.getString("guest_lastname"));
                guest.setEmail(rs.getString("guest_email"));
                guests.add(guest);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        }
        return guests;
    }

    public void updateGuestById(Guest guest) throws SQLException {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-");
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE guests SET guest_name = ?, guest_lastname = ?, guest_email = ? WHERE guest_id = ?")) {
            ps.setString(1, guest.getFirstName());
            ps.setString(2, guest.getLastName());
            ps.setString(3, guest.getEmail());
            ps.setString(4, guest.getGuestId());
            ps.executeUpdate();
        }
    }

    public void deleteGuestById(String guestId) throws SQLException {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-");
             PreparedStatement ps = con.prepareStatement("DELETE FROM guests WHERE guest_id = ?")) {
            ps.setString(1, guestId);
            ps.executeUpdate();
        }
    }

    public boolean testConnection() {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelkey", "root", "1Samet12-")) {
            return con != null && !con.isClosed();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
