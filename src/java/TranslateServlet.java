import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TranslateServlet")
public class TranslateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        String text = request.getParameter("text");
        String lang = request.getParameter("lang");
        PrintWriter out = response.getWriter();

        // Validate input
        if (text == null || lang == null) {
            out.write("Invalid request");
            return;
        }

        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "priya1406");

            String columnName = "description_" + lang;
            String query = "SELECT " + columnName + " FROM postal_scheme1 WHERE scheme_name = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, text);
            rs = stmt.executeQuery();

            if (rs.next()) {
                out.write(rs.getString(1));
            } else {
                out.write(text); // Fallback to original text if no translation found
            }
        } catch (Exception e) {
            out.write("Error: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
    }
}
