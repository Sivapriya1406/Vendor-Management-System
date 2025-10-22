import java.sql.Connection;
import java.sql.DriverManager;

public class DButil {
    // Replace with your Oracle DB connection details
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USERNAME = "system";  // Your DB username
    private static final String DB_PASSWORD = "priya1406";  // Your DB password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load Oracle JDBC driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Establish connection
            conn = DriverManager.getConnection(JDBC_URL, DB_USERNAME, DB_PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
