package backend;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Jake Watts
 */
public class StockOrderManager {
    public static boolean addStockOrder(StockOrder order) {
        String sql = "INSERT INTO StockOrders "
                   + "(MedicineID, StaffID, OrderDate, QuantityOrdered, SupplierName, OrderStatus)"
                   + " VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,order.getMedicine().getMedicineID());
            stmt.setInt(2, order.getOrderedBy().getStaffID());
            stmt.setDate(3, Date.valueOf(order.getOrderDate()));
            stmt.setInt(4, order.getQuantityOrdered());
            stmt.setString(5, order.getSupplierName());
            stmt.setString(6, order.getStatus());
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add stock order: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static StockOrder getStockOrderByID(int orderID) {
        String sql = "SELECT * FROM StockOrders WHERE OrderID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Medicine medicine = MedicineManager.getMedicineByID(rs.getInt("MedicineID"));
                Staff orderedBy = StaffManager.getStaffByID(rs.getInt("StaffID"));
                StockOrder order = new StockOrder
                (
                      rs.getInt("OrderID"),
                      medicine,
                      orderedBy,
                      rs.getString("SupplierName"),
                      rs.getInt("QuantityOrdered"),
                      rs.getDate("OrderDate").toLocalDate(),
                      rs.getString("OrderStatus")
                      
                );
                DBConnection.closeConnection(conn);
                return order;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get stock order: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static ArrayList<StockOrder> getAllStockOrders() {
        String sql = "SELECT * FROM StockOrders";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return null;
        }
        ArrayList<StockOrder> orders = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medicine medicine = MedicineManager.getMedicineByID(rs.getInt("MedicineID"));
                Staff orderedBy = StaffManager.getStaffByID(rs.getInt("StaffID"));
                StockOrder order = new StockOrder
                (
                     rs.getInt("OrderID"),
                      medicine,
                      orderedBy,
                      rs.getString("SupplierName"),
                      rs.getInt("QuantityOrdered"),
                      rs.getDate("OrderDate").toLocalDate(),
                      rs.getString("OrderStatus")   
                );
                orders.add(order);
            }

            DBConnection.closeConnection(conn);
            return orders;
        } catch (SQLException e) {
            System.out.println("Failed to get stock orders: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean updateStockOrder(StockOrder order) {
        String sql = "UPDATE StockOrders SET MedicineID = ?,"
                   + " StaffID = ?, OrderDate = ?,"
                   + " QuantityOrdered = ?, SupplierName = ?,"
                   + " OrderStatus = ? WHERE OrderID = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            return false;
        }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,order.getMedicine().getMedicineID());
            stmt.setInt(2, order.getOrderedBy().getStaffID());
            stmt.setDate(3, Date.valueOf(order.getOrderDate()));
            stmt.setInt(4, order.getQuantityOrdered());
            stmt.setString(5, order.getSupplierName());
            stmt.setString(6, order.getStatus());
            stmt.setInt(7, order.getOrderID());
            stmt.executeUpdate();
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to update stock order: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
}
