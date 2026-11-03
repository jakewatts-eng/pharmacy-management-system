package backend;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 *
 * @author Jake Watts
 */
public class DispensingLogManager {
    public static boolean addDispensingLog(DispensingLog log) {
        String sql = "INSERT INTO DispensingLogs "
                    + "(PrescriptionID, StaffID, DispensedDateTime, Outcome)"
                    + " VALUES (?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
             if (conn == null) {
                return false;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, log.getPrescription().getPrescriptionID());
            stmt.setInt(2, log.getStaff().getStaffID());
            stmt.setTimestamp(3, Timestamp.valueOf(log.getTimestamp()));
            stmt.setString(4, log.getOutcome());
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add dispensing log: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static ArrayList<DispensingLog> getLogsByPrescriptionID(int prescriptionID) {
        String sql = "SELECT * FROM DispensingLogs WHERE PrescriptionID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        ArrayList<DispensingLog> logs = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, prescriptionID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DispensingLog log = new DispensingLog
                        (
                                rs.getInt("LogID"),
                                PrescriptionManager.getPrescriptionByID
                                (rs.getInt("PrescriptionID")),
                                StaffManager.getStaffByID(rs.getInt("StaffID")),
                                rs.getTimestamp("DispensedDateTime").toLocalDateTime(),
                                rs.getString("Outcome")
                                
                        );
                logs.add(log);
            }
            DBConnection.closeConnection(conn);
            return logs;
        } catch (SQLException e) {
            System.out.println("Failed to get dispensing logs: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static ArrayList<DispensingLog> getAllDispensingLogs() {
        String sql = "SELECT * FROM DispensingLogs";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        ArrayList<DispensingLog> logs = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DispensingLog dispensingLog = new DispensingLog
                (
                        rs.getInt("LogID"),
                        PrescriptionManager.getPrescriptionByID
                        (rs.getInt("PrescriptionID")),
                        StaffManager.getStaffByID(rs.getInt("StaffID")),
                        rs.getTimestamp("DispensedDateTime").toLocalDateTime(),
                        rs.getString("Outcome")
                );
                logs.add(dispensingLog);
            }

            DBConnection.closeConnection(conn);
            return logs;
        } catch (SQLException e) {
            System.out.println("Failed to get dispensing logs: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }

    
}
