

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SaveUserServlet")
public class SaveUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    
    private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String DB_USER = "system";
    private static final String DB_PASSWORD = "priya1406";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String gender = request.getParameter("gender");
        double income = Double.parseDouble(request.getParameter("income"));
        String employment = request.getParameter("employment_status");
        String phone = request.getParameter("phone_number");

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "INSERT INTO user_profile (name, age, gender, income, employment_status, phone_number) VALUES (?, ?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, gender);
            stmt.setDouble(4, income);
            stmt.setString(5, employment);
            stmt.setString(6, phone);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                out.println("<h3>✅ User information saved successfully!</h3>");
                out.println("<p>We'll send you scheme recommendations soon!</p>");
            } else {
                out.println("<h3>❌ Failed to save user data.</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>❌ Error: " + e.getMessage() + "</h3>");
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
