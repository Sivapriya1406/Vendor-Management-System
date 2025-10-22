package qrcode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseHelper {
    
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    
    public void saveToDatabase(long qrId, String address, String qrCodePath) throws SQLException {
        String sql = "INSERT INTO tracking_address (qr_id, address, path_to_qr) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            
            statement.setLong(1, qrId);  
            statement.setString(2, address);  
            statement.setString(3, qrCodePath);  

            
            int rowsInserted = statement.executeUpdate();

            
            if (rowsInserted > 0) {
                System.out.println("QR code data saved successfully! Rows inserted: " + rowsInserted);
            } else {
                System.out.println("No rows were inserted into the database.");
            }

        } catch (SQLException e) {
            
            System.out.println("Error while inserting data into database: " + e.getMessage());
            throw e;
        }
    }
}
