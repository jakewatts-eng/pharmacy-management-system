package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Jake Watts
 */
public class DBConnection {
    private static final String DB_URL = 
            "jdbc:ucanaccess://database/PharmacyDB.accdb";
    public static Connection getConnection(){
        try {
           return DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            System.out.println(e.getLocalizedMessage());
            return null;
        }
        
    }
    
    public static void closeConnection(Connection conn){
        try {
            if(conn != null){
                conn.close();
                System.out.println("Database connection closed successfully");
            }
        } catch (SQLException e) {
            System.out.println("Failed to close the connection: "+e.getLocalizedMessage());
        }
    }
}
