import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/getQrDetails")
public class GetQrDetailsServlet extends HttpServlet {

    // Database connection details
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        
        String qrIdParam = request.getParameter("qrId");
        PrintWriter out = response.getWriter();

        
        if (qrIdParam == null || qrIdParam.trim().isEmpty()) {
            out.write("{\"success\": false, \"message\": \"QR ID is required.\"}");
            return;
        }

        long qrId;
        try {
            qrId = Long.parseLong(qrIdParam);
        } catch (NumberFormatException e) {
            out.write("{\"success\": false, \"message\": \"Invalid QR ID.\"}");
            return;
        }

        // SQL queries
        String queryAddress = "SELECT address FROM tracking_address WHERE qr_id = ?";
        String queryStatus = "SELECT status FROM tracking_status WHERE qr_id = ? ORDER BY status_date DESC FETCH FIRST 1 ROWS ONLY";

        try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD)) {
            String address = null;
            String status = null;

            // Query for address
            try (PreparedStatement addressStmt = connection.prepareStatement(queryAddress)) {
                addressStmt.setLong(1, qrId);
                ResultSet rs = addressStmt.executeQuery();
                if (rs.next()) {
                    address = rs.getString("address");
                }
            }

            // Query for status
            try (PreparedStatement statusStmt = connection.prepareStatement(queryStatus)) {
                statusStmt.setLong(1, qrId);
                ResultSet rs = statusStmt.executeQuery();
                if (rs.next()) {
                    status = rs.getString("status");
                }
            }

            // If address is found, send data as JSON
            if (address != null) {
                out.write("{\"success\": true, \"qrId\": \"" + qrId + "\", \"address\": \"" + address + "\", \"status\": \"" + status + "\"}");
            } else {
                // No data found
                out.write("{\"success\": false, \"message\": \"No data found for the provided QR ID.\"}");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            out.write("{\"success\": false, \"message\": \"Database error: " + e.getMessage() + "\"}");
        }
    }

    @Override
    public void init() throws ServletException {
        super.init();
        // Load Oracle JDBC driver
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("JDBC Driver not found: " + e.getMessage());
        }
    }
}
