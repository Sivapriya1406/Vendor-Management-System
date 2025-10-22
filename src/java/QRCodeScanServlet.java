import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class QRCodeScanServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(QRCodeScanServlet.class.getName());
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");

        String tokenIdStr = request.getParameter("token_id");

        if (tokenIdStr == null || tokenIdStr.trim().isEmpty()) {
            response.getWriter().write("Invalid Token ID!");
            return;
        }

        int tokenId;
        try {
            tokenId = Integer.parseInt(tokenIdStr);
        } catch (NumberFormatException e) {
            response.getWriter().write("Invalid Token ID format!");
            return;
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);

            // 🔹 Step 1: Check if Token ID exists in `aadhar` table
            String checkQuery = "SELECT * FROM aadhar WHERE token_id = ?";
            ps = conn.prepareStatement(checkQuery);
            ps.setInt(1, tokenId);
            rs = ps.executeQuery();

            if (!rs.next()) {
                response.getWriter().write("<h1>Invalid Token ID. Not Found in Database.</h1>");
                return;
            }
            rs.close();
            ps.close();

            // 🔹 Step 2: Update `status` column to "Received"
            String updateQuery = "UPDATE aadhar SET status = 'Received' WHERE token_id = ?";
            ps = conn.prepareStatement(updateQuery);
            ps.setInt(1, tokenId);
            int rowsUpdated = ps.executeUpdate();
            ps.close();

            if (rowsUpdated > 0) {
                response.getWriter().write("<h1>QR Code Received Successfully!</h1>");
                response.getWriter().write("<p>Token ID: " + tokenId + "</p>");
                LOGGER.info("Status updated to 'Received' for Token ID: " + tokenId);
            } else {
                response.getWriter().write("<h1>Error: Could not update status.</h1>");
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error while updating status", e);
            response.getWriter().write("<h1>Database Error.</h1><p>" + e.getMessage() + "</p>");
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Error closing database resources", e);
            }
        }
    }
}
