package backend;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Jake Watts
 */
public class StaffManager {
    public static boolean addStaff(Staff staff) {
        String sql = "INSERT INTO Staff "
                   + "(FirstName, LastName, Role, Username, Password)"
                   + " VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return false;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, staff.getFirstName());
            stmt.setString(2, staff.getLastName());
            stmt.setString(3, staff.getRole());
            stmt.setString(4, staff.getUsername());
            stmt.setString(5, staff.getPassword());
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add staff: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static Staff getStaffByID(int staffID) {
        String sql = "SELECT * FROM Staff WHERE StaffID = ?";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, staffID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Staff staff = new Staff(
                        rs.getInt("StaffID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Role"),
                        rs.getString("Username"),
                        rs.getString("Password")
                );
                DBConnection.closeConnection(conn);
                return staff;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get staff: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static Staff getStaffByUsername(String username) {
        String sql = "SELECT * FROM Staff WHERE Username = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Staff staff = new Staff
                (
                        rs.getInt("StaffID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Role"),
                        rs.getString("Username"),
                        rs.getString("Password")
                );
                DBConnection.closeConnection(conn);
                return staff;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get staff: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static ArrayList<Staff> getAllStaff() {
        String sql = "SELECT * FROM Staff";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }

        ArrayList<Staff> staffList = new ArrayList<>();

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Staff staff = new Staff(
                        rs.getInt("StaffID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Role"),
                        rs.getString("Username"),
                        rs.getString("Password")
                );
                staffList.add(staff);
            }

            DBConnection.closeConnection(conn);
            return staffList;

        } catch (SQLException e) {
            System.out.println("Failed to get staff: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean updateStaff(Staff staff) {
        String sql = "UPDATE Staff SET FirstName = ?, LastName = ?,"
                   + " Role = ?, Username = ?, Password = ? WHERE StaffID = ?";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return false;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, staff.getFirstName());
            stmt.setString(2, staff.getLastName());
            stmt.setString(3, staff.getRole());
            stmt.setString(4, staff.getUsername());
            stmt.setString(5, staff.getPassword());
            stmt.setInt(6, staff.getStaffID());
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to update staff: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
}
