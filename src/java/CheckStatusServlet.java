import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.text.SimpleDateFormat;

@WebServlet("/CheckStatusServlet")
public class CheckStatusServlet extends HttpServlet {
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        String qrIdParam = request.getParameter("qrId");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>QR Status</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; }");
        out.println(".container { max-width: 700px; margin: auto; background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); }");
        out.println("h1 { text-align: center; color: #333; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #007bff; color: white; }");
        out.println(".map-button { background-color: #28a745; color: white; padding: 10px 20px; border: none; cursor: pointer; text-decoration: none; display: block; text-align: center; margin: 20px auto; width: 200px; border-radius: 5px; font-size: 16px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Article Status</h1>");

        if (qrIdParam == null || qrIdParam.trim().isEmpty()) {
            out.println("<p class='error'>QR ID is required.</p>");
            out.println("</div></body></html>");
            return;
        }

        long qrId;
        try {
            qrId = Long.parseLong(qrIdParam);
        } catch (NumberFormatException e) {
            out.println("<p class='error'>Invalid QR ID format.</p>");
            out.println("</div></body></html>");
            return;
        }

        String statusQuery = "SELECT status_date, status, location FROM tracking_status WHERE qr_id = ? ORDER BY status_date DESC";
        String destinationQuery = "SELECT address FROM tracking_address WHERE qr_id = ?";
        String latestLocationQuery = "SELECT location FROM tracking_status WHERE qr_id = ? ORDER BY status_date DESC FETCH FIRST 1 ROWS ONLY";

        String destinationAddress = "";
        String latestLocation = "";
        
        try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD)) {
            // Fetch destination address
            try (PreparedStatement destStmt = connection.prepareStatement(destinationQuery)) {
                destStmt.setLong(1, qrId);
                ResultSet destRs = destStmt.executeQuery();
                if (destRs.next()) {
                    destinationAddress = destRs.getString("address");
                }
            }

            // Fetch latest location
            try (PreparedStatement locStmt = connection.prepareStatement(latestLocationQuery)) {
                locStmt.setLong(1, qrId);
                ResultSet locRs = locStmt.executeQuery();
                if (locRs.next()) {
                    latestLocation = locRs.getString("location");
                }
            }

            // Fetch tracking status
            try (PreparedStatement stmt = connection.prepareStatement(statusQuery)) {
                stmt.setLong(1, qrId);
                ResultSet rs = stmt.executeQuery();

                out.println("<table>");
                out.println("<tr><th>Status Date & Time</th><th>Status</th><th>Location</th></tr>");
                boolean hasResults = false;

                SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

                while (rs.next()) {
                    hasResults = true;
                    Timestamp statusDate = rs.getTimestamp("status_date");
                    String formattedDate = dateTimeFormat.format(statusDate);
                    String location = rs.getString("location");

                    out.println("<tr>");
                    out.println("<td>" + formattedDate + "</td>");
                    out.println("<td>" + rs.getString("status") + "</td>");
                    out.println("<td>" + location + "</td>");
                    out.println("</tr>");
                }

                out.println("</table>");

                // Add Map button only once
                if (hasResults) {
                    out.println("<br><br>");
                    out.println("<a href='map.html?source=" + latestLocation + "&destination=" + destinationAddress + "' class='map-button'>View on Map</a>");
                }

                if (!hasResults) {
                    out.println("<p>No status found for the provided QR ID.</p>");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<p class='error'>Database error: " + e.getMessage() + "</p>");
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("JDBC Driver not found: " + e.getMessage());
        }
    }
}
