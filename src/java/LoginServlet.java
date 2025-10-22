import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

       
        if ("admin".equals(role) && "admin123".equals(username) && "adminpass".equals(password)) {
            
            response.sendRedirect("admin-dashboard.html");
        } else if ("user".equals(role) && "user123".equals(username) && "password".equals(password)) {
            
            response.sendRedirect("user-dashboard.jsp");
        } else {
            
            response.getWriter().println("<script>alert('Invalid credentials or role');window.location='login.html';</script>");
        }
    }
}
