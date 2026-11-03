package backend;

import java.util.ArrayList;
import java.sql.*;
/**
 *
 * @author Jake Watts
 */
public class PrescriptionItemManager {
    public static ArrayList<PrescriptionItem> getItemsByPrescriptionID(int prescriptionID) {
        String sql = "SELECT * FROM PrescriptionItems WHERE PrescriptionID = ?";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }
        ArrayList<PrescriptionItem> items = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, prescriptionID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medicine medicine = MedicineManager.getMedicineByID(rs.getInt("MedicineID"));
                PrescriptionItem item = new PrescriptionItem(
                    rs.getInt("PrescriptionItemID"),
                    medicine,
                    rs.getInt("QuantityPrescribed"),
                    rs.getString("Instructions")
                );
                items.add(item);
            }
            DBConnection.closeConnection(conn);
            return items;
        } catch (SQLException e) {
            System.out.println("Failed to get prescription items: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean addPrescriptionItem(int prescriptionID, PrescriptionItem item) {
        String sql = "INSERT INTO PrescriptionItems "
                   + "(PrescriptionID, MedicineID, QuantityPrescribed, Instructions)"
                   + " VALUES (?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return false;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, prescriptionID);
            stmt.setInt(2, item.getMedicine().getMedicineID());
            stmt.setInt(3, item.getQuantity());
            stmt.setString(4, item.getInstructions());

            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add prescription item: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
}
