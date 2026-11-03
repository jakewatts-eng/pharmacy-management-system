package backend;
import java.sql.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
/**
 *
 * @author Jake Watts
 */
public class PrescriptionManager {
    public static Prescription getPrescriptionByID(int prescriptionID) {
        String sql = "SELECT * FROM Prescriptions WHERE PrescriptionID = ?";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, prescriptionID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Customer customer = CustomerManager.getCustomerByID(rs.getInt("CustomerID"));
                ArrayList<PrescriptionItem> items = 
                        PrescriptionItemManager.getItemsByPrescriptionID(prescriptionID);

                Prescription prescription = new Prescription(
                        rs.getInt("PrescriptionID"),
                        customer,
                        StaffManager.getStaffByID(rs.getInt("StaffID")),
                        rs.getString("PrescribingDoctor"),
                        rs.getTimestamp("DateIssued").toLocalDateTime(),
                        rs.getString("Status"),
                        items
                        
                );
                
                DBConnection.closeConnection(conn);
                return prescription;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get prescription: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean addPrescription(Prescription prescription) {
        String sql = "INSERT INTO Prescriptions"
                   + " (CustomerID, StaffID, PrescribingDoctor,"
                   + " DateIssued, Status) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, prescription.getCustomer().getCustomerID());
            stmt.setInt(2, prescription.getIssuedBy().getStaffID());
            stmt.setString(3, prescription.getPrescribingDoctor());
            stmt.setTimestamp(4, Timestamp.valueOf(prescription.getDateIssued()));
            stmt.setString(5, prescription.getStatus());
            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();
            int newPrescriptionID = -1;
            if (generatedKeys.next()) {
                newPrescriptionID = generatedKeys.getInt(1);
            }
                for (int i = 0; i < prescription.getItems().size(); i++) {
                    PrescriptionItem item = prescription.getItems().get(i);
                    PrescriptionItemManager.addPrescriptionItem(newPrescriptionID, item);
                }
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add prescription: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static ArrayList<Prescription> getAllPrescriptions() {
        String sql = "SELECT * FROM Prescriptions";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        ArrayList<Prescription> prescriptions = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Customer customer = 
                CustomerManager.getCustomerByID(rs.getInt("CustomerID"));
                Staff staff = StaffManager.getStaffByID(rs.getInt("StaffID"));
                ArrayList<PrescriptionItem> items =
                PrescriptionItemManager.getItemsByPrescriptionID
                (rs.getInt("PrescriptionID"));
                Prescription prescription = new Prescription
                (
                        rs.getInt("PrescriptionID"),
                        customer,
                        staff,
                        rs.getString("PrescribingDoctor"),
                        rs.getTimestamp("DateIssued").toLocalDateTime(),
                        rs.getString("Status"),
                        items
                );
                prescriptions.add(prescription);
            }

            DBConnection.closeConnection(conn);
            return prescriptions;
        } catch (SQLException e) {
            System.out.println("Failed to get prescriptions: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean updateStatus(int prescriptionID, String newStatus) {
        String sql = "UPDATE Prescriptions SET Status = ? WHERE PrescriptionID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newStatus);
            stmt.setInt(2, prescriptionID);
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to update prescription status: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    
}
