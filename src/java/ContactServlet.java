import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ContactServlet")
public class ContactServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String subject = request.getParameter("subject");
        String message = request.getParameter("message");

        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Message Received</title></head><body>");
        out.println("<h2>Thank you, " + name + "!</h2>");
        out.println("<p>Your message has been received successfully.</p>");
        out.println("<p><strong>Email:</strong> " + email + "</p>");
        out.println("<p><strong>Subject:</strong> " + subject + "</p>");
        out.println("<p><strong>Message:</strong> " + message + "</p>");
        out.println("<a href='contact.jsp'>Go Back</a>");
        out.println("</body></html>");
    }
}
