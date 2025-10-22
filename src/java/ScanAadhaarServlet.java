import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.sql.*;
import java.io.*;

@WebServlet("/ScanAadhaarServlet")
public class ScanAadhaarServlet extends HttpServlet {

    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");

        String tokenIdStr = request.getParameter("token_id");

        
        if (tokenIdStr == null || tokenIdStr.trim().isEmpty()) {
            response.getWriter().write("Token ID cannot be empty or invalid!");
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

        try {
            conn = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);

            // Step 2: Update the status to 'received' for the scanned token_id
            String updateQuery = "UPDATE aadhar SET status = 'received' WHERE token_id = ?";
            ps = conn.prepareStatement(updateQuery);
            ps.setInt(1, tokenId);
            int rowsUpdated = ps.executeUpdate();

            // Step 3: Check if the status update was successful
            if (rowsUpdated > 0) {
                response.getWriter().write("<h1>Status updated successfully!</h1>");
                response.getWriter().write("<p>Token ID: " + tokenId + " has been marked as received.</p>");
            } else {
                response.getWriter().write("<h1>Token ID not found or already processed!</h1>");
            }

        } catch (SQLException e) {
            response.getWriter().write("<h1>Error processing the request.</h1>");
            response.getWriter().write("<p>" + e.getMessage() + "</p>");
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                response.getWriter().write("<h1>Error closing database resources</h1>");
            }
        }
    }
}
