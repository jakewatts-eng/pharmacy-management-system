package backend;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Jake Watts
 */
public class CustomerManager {
    
    public static boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO Customers "
                   + "(FirstName, LastName, DateOfBirth,"
                   + " ContactNumber, Allergies) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
            if(conn == null){
                return false;
            }
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getLastName());
            stmt.setDate(3,Date.valueOf(customer.getDateOfBirth()));
            stmt.setString(4, customer.getContactNumber());
            stmt.setString(5, customer.getAllergiesAsString());
            
            stmt.execute();
            System.out.println("Customer added successfully");
            DBConnection.closeConnection(conn);
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add customer: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }
    
    public static Customer getCustomerByID(int customerID) {
        String sql = "SELECT * FROM Customers WHERE CustomerID = ?";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, customerID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Customer customer = new Customer
                (
                        rs.getInt("CustomerID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getDate("DateOfBirth").toLocalDate(),
                        rs.getString("ContactNumber"),
                        rs.getString("Allergies")
                );
                DBConnection.closeConnection(conn);
                return customer;
            }
            DBConnection.closeConnection(conn);
            return null;

        } catch (SQLException e) {
            System.out.println("Failed to get customer: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static ArrayList<Customer> getAllCustomers() {
        String sql = "SELECT * FROM Customers";
        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return null;
            }

        ArrayList<Customer> customers = new ArrayList<>();

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer
                (
                        rs.getInt("CustomerID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getDate("DateOfBirth").toLocalDate(),
                        rs.getString("ContactNumber"),
                        rs.getString("Allergies")
                );
                customers.add(customer);
            }

            DBConnection.closeConnection(conn);
            return customers;

        } catch (SQLException e) {
            System.out.println("Failed to get customers: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return null;
        }
    }
    
    public static boolean updateCustomer(Customer customer) {
        String sql = "UPDATE Customers SET FirstName = ?, LastName = ?,"
                   + " DateOfBirth = ?, ContactNumber = ?, Allergies = ?"
                   + " WHERE CustomerID = ?";

        Connection conn = DBConnection.getConnection();
            if (conn == null) {
                return false;
            }

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getLastName());
            stmt.setDate(3,Date.valueOf(customer.getDateOfBirth()));
            stmt.setString(4, customer.getContactNumber());
            stmt.setString(5, customer.getAllergiesAsString());
            stmt.setInt(6, customer.getCustomerID());
            stmt.executeUpdate();
            
            DBConnection.closeConnection(conn);
            return true;

        } catch (SQLException e) {
            System.out.println("Failed to update customer: " + e.getMessage());
            DBConnection.closeConnection(conn);
            return false;
        }
    }

}
