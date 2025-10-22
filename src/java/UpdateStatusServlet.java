import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStatusServlet")
public class UpdateStatusServlet extends HttpServlet {
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");

        
        String qrIdParam = request.getParameter("qrId");
        String status = request.getParameter("status");
        String location = request.getParameter("location");


        
        if (qrIdParam == null || qrIdParam.trim().isEmpty() || status == null || status.trim().isEmpty()) {
            response.getWriter().write("<h1>Error: QR ID and Status are required fields!</h1>");
            return;
        }

        long qrId;
        try {
            qrId = Long.parseLong(qrIdParam); // Convert QR ID to a long
        } catch (NumberFormatException e) {
            response.getWriter().write("<h1>Error: Invalid QR ID format!</h1>");
            return;
        }

       
        LocalDateTime currentDateTime = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(currentDateTime);

        
        String sql = "INSERT INTO tracking_status (status_id, qr_id, status_date, status,location) VALUES ( status_id_seq.NEXTVAL, ?, ?, ?,?)";

        
        try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            
            statement.setLong(1, qrId);
            statement.setTimestamp(2, timestamp);
            statement.setString(3, status);
            statement.setString(4, location);

            
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                response.getWriter().write("<h1>Status Updated Successfully!</h1>");
                response.getWriter().write("<p>QR ID: " + qrId + "</p>");
                response.getWriter().write("<p>Status: " + status + "</p>");
                response.getWriter().write("<p>location: " + location + "</p>");
                response.getWriter().write("<p>Timestamp: " + currentDateTime + "</p>");
            } else {
                response.getWriter().write("<h1>Error: No rows were inserted.</h1>");
            }
        } catch (SQLException e) {
            response.getWriter().write("<h1>Database Error: " + e.getMessage() + "</h1>");
            e.printStackTrace();
        }
    }
}
