package main;

import backend.DBConnection;
import frontend.LoginScreen;
import java.sql.Connection;
import javax.swing.JOptionPane;

/**
 * Entry point for the Pharmacy Management System.
 * Checks that the database can be reached, then opens the login screen.
 *
 * @author Jake Watts
 */
public class PharmacySystemMain {

    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(null,
                    "Could not open the database (database/PharmacyDB.accdb).\n"
                    + "Run the app from the project folder so the database can be found.",
                    "Database error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        DBConnection.closeConnection(conn);

        java.awt.EventQueue.invokeLater(() -> new LoginScreen().setVisible(true));
    }
}
