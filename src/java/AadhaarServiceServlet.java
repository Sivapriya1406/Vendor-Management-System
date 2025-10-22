import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.nio.file.*;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/AadhaarServiceServlet")
public class AadhaarServiceServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(AadhaarServiceServlet.class.getName());
    private static final String QR_CODE_DIRECTORY = "/glassfish/domains/domain1/applications/tracking/qrcodes1/";
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        String name = request.getParameter("name");

        if (name == null || name.trim().isEmpty()) {
            response.getWriter().write("Name cannot be empty!");
            return;
        }

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);

            // Step 1: Check if today's limit (20 entries) is exceeded
            String countQuery = "SELECT COUNT(*) FROM aadhar WHERE TRUNC(created_at) = TRUNC(SYSDATE)";
            ps = conn.prepareStatement(countQuery);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                int count = rs.getInt(1);
                
                if (count >= 20) {
                    response.getWriter().write("You can try again tomorrow.");
                    return;
                }
            }
            rs.close();
            ps.close();

            // Step 2: Insert Aadhaar data (Token ID using sequence)
            String insertQuery = "INSERT INTO aadhar (token_id, name, created_at) VALUES (aadhaar_seq.NEXTVAL, ?, SYSTIMESTAMP)";
            ps = conn.prepareStatement(insertQuery);
            ps.setString(1, name);
            ps.executeUpdate();

            // Step 3: Generate the QR code (storing Token ID)
            int tokenId = getGeneratedTokenId(conn);
            generateQRCode(String.valueOf(tokenId), tokenId);

            // Step 4: Respond with success message
            response.getWriter().write("<h1>QR Code Generated Successfully!</h1>");
            response.getWriter().write("<p>Token ID: " + tokenId + "</p>");
            response.getWriter().write("<p>Name: " + name + "</p>");

            LOGGER.info("QR Code generated successfully for Token ID: " + tokenId);

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error processing the Aadhaar service", e);
            response.getWriter().write("<h1>Error processing the Aadhaar service.</h1>");
            response.getWriter().write("<p>" + e.getMessage() + "</p>");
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

    private int getGeneratedTokenId(Connection conn) throws SQLException {
        // Retrieve the last inserted token_id
        String selectQuery = "SELECT aadhaar_seq.CURRVAL FROM dual";
        try (PreparedStatement ps = conn.prepareStatement(selectQuery); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return -1; // Error case
    }

    private void generateQRCode(String data, int tokenId) throws IOException {
        String filePath = QR_CODE_DIRECTORY + tokenId + ".png";
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 300, 300);

            // Ensure the directory exists
            File directory = new File(QR_CODE_DIRECTORY);
            if (!directory.exists() && !directory.mkdirs()) {
                throw new IOException("Failed to create QR code directory.");
            }

            // Save the QR Code
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", Paths.get(filePath));
            LOGGER.info("QR Code saved at: " + filePath);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error generating QR Code", e);
            throw new IOException("Error generating QR code: " + e.getMessage(), e);
        }
    }
}
