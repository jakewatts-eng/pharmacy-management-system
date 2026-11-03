package backend;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Jake Watts
 */
public class MedicineManager {
    public static boolean addMedicine(Medicine medicine) {
        String sql = "INSERT INTO Medicines "
                   + "(MedicineName, Dosage, Manufacturer, StockQuantity,"
                   + " ReorderLevel, UnitPrice, IsControlled, ExpiryDate)"
                   + " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, medicine.getMedicineName());
            stmt.setString(2, medicine.getDosage());
            stmt.setString(3, medicine.getManufacturer());
            stmt.setInt(4, medicine.getCurrentStock());
            stmt.setInt(5, medicine.getMinStockLevel());
            stmt.setDouble(6, medicine.getPrice());
            stmt.setBoolean(7, medicine.isControlled());
            stmt.setDate(8, Date.valueOf(medicine.getExpiryDate()));

            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add medicine: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static Medicine getMedicineByID(int medicineID) {
        String sql = "SELECT * FROM Medicines WHERE MedicineID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, medicineID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Medicine medicine = new Medicine
                (
                        rs.getInt("MedicineID"),
                        rs.getString("MedicineName"),
                        rs.getString("Dosage"),
                        rs.getInt("StockQuantity"),
                        rs.getInt("ReorderLevel"),
                        rs.getDouble("UnitPrice"),
                        rs.getBoolean("IsControlled"),
                        rs.getDate("ExpiryDate").toLocalDate(),
                        rs.getString("Manufacturer")
                );
                DBConnection.closeConnection(conn);
                return medicine;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get medicine: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static ArrayList<Medicine> getAllMedicines() {
        String sql = "SELECT * FROM Medicines";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        ArrayList<Medicine> medicines = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medicine medicine = new Medicine
                (
                    rs.getInt("MedicineID"),
                    rs.getString("MedicineName"),
                    rs.getString("Dosage"),
                    rs.getInt("StockQuantity"),
                    rs.getInt("ReorderLevel"),
                    rs.getDouble("UnitPrice"),
                    rs.getBoolean("IsControlled"),
                    rs.getDate("ExpiryDate").toLocalDate(),
                    rs.getString("Manufacturer")
                );
                medicines.add(medicine);
            }

            DBConnection.closeConnection(conn);
            return medicines;
        } catch (SQLException e) {
            System.out.println("Failed to get medicines: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean updateMedicine(Medicine medicine) {
        String sql = "UPDATE Medicines SET MedicineName = ?, Dosage = ?,"
                   + " Manufacturer = ?,"
                   + " StockQuantity = ?, ReorderLevel = ?, UnitPrice = ?,"
                   + " IsControlled = ?, ExpiryDate = ? WHERE MedicineID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, medicine.getMedicineName());
            stmt.setString(2, medicine.getDosage());
            stmt.setString(3, medicine.getManufacturer());
            stmt.setInt(4, medicine.getCurrentStock());
            stmt.setInt(5, medicine.getMinStockLevel());
            stmt.setDouble(6, medicine.getPrice());
            stmt.setBoolean(7, medicine.isControlled());
            stmt.setDate(8, Date.valueOf(medicine.getExpiryDate()));
            stmt.setInt(9, medicine.getMedicineID());
            
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to update medicine: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    
    
}
