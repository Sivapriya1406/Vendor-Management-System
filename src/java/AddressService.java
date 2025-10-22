import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AddressService {
    public void saveAddress(String uniqueId, String address, String qrPath) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe"; // Update with your DB details
        String username = "system";
        String password = "priya1406";

        String sql = "INSERT INTO tracking_address (qr_id, address, path) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, uniqueId);
            stmt.setString(2, address);
            stmt.setString(3, qrPath);
            stmt.executeUpdate();

            System.out.println("Address saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
