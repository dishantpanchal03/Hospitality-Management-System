package hospitality_mgmt;

import javax.swing.*;
import java.sql.*;

public class HospitalityManagementSystem {
    public static void main(String[] args) {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospitality", "root", "password@0311");

            // Launch GUI
            SwingUtilities.invokeLater(() -> new MainMenuGUI(conn));

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database connection failed: " + e.getMessage());
        }
    }
}
