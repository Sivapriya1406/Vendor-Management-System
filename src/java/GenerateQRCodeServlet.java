package qrcode;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/generateQRCode")
public class GenerateQRCodeServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(GenerateQRCodeServlet.class.getName());
    private static final String QR_CODE_DIRECTORY = "/glassfish/domains/domain1/applications/tracking/qrcodes/";
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";
    private static final String DB_PASSWORD = "priya1406";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        String address = request.getParameter("address");

        if (address == null || address.trim().isEmpty()) {
            response.getWriter().write("Address cannot be empty!");
            return;
        }

        long qrId = generateUniqueId();
        String qrCodePath;

        try {
            qrCodePath = generateQRCode(qrId, address);
            saveToDatabase(qrId, address, qrCodePath);

            response.getWriter().write("<h1>QR Code Generated Successfully!</h1>");
            response.getWriter().write("<p>QR ID: " + qrId + "</p>");
            response.getWriter().write("<p>QR Code Path: " + qrCodePath + "</p>");

            LOGGER.info("QR Code generated successfully for address: " + address);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error generating QR code", e);
            response.getWriter().write("<h1>Error Generating QR Code</h1>");
            response.getWriter().write("<p>" + e.getMessage() + "</p>");
        }
    }

    private long generateUniqueId() {
        return System.currentTimeMillis(); // Unique numeric ID based on the current timestamp
    }

    private String generateQRCode(long qrId, String address) throws IOException {
        String qrCodeText = "ID: " + qrId + "\nAddress: " + address;
        String filePath = QR_CODE_DIRECTORY + qrId + ".png";

        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(qrCodeText, BarcodeFormat.QR_CODE, 300, 300);

            File qrFile = new File(filePath);
            if (!qrFile.getParentFile().exists()) {
                if (qrFile.getParentFile().mkdirs()) {
                    LOGGER.info("Created QR code directory: " + qrFile.getParentFile());
                } else {
                    throw new IOException("Failed to create directory for QR codes.");
                }
            }

            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", qrFile.toPath());
            LOGGER.info("QR Code saved at: " + filePath);
        } catch (WriterException e) {
            throw new IOException("Error generating QR Code: " + e.getMessage(), e);
        }

        return filePath;
    }

    private void saveToDatabase(long qrId, String address, String qrCodePath) throws SQLException {
        String sql = "INSERT INTO tracking_address (qr_id, address, path_to_qr) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, qrId);
            statement.setString(2, address);
            statement.setString(3, qrCodePath);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                LOGGER.info("Inserted data into database successfully. QR ID: " + qrId);
            } else {
                LOGGER.warning("No rows inserted into the database.");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error inserting data into the database", e);
            throw e;
        }
    }
}
