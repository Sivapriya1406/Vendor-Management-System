<%@ page session="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>QR Details</title>
</head>
<body>
    <%
        // Ensure user is logged in
        String username = (String) session.getAttribute("username");
        String role = (String) session.getAttribute("role");

        if (username == null || !"user".equals(role)) {
    %>
        <h3>Unauthorized access. Please log in first.</h3>
        <a href="login.jsp">Go to Login</a>
    <%
            return;
        }
    %>

    <h2>Welcome, <%= username %>!</h2>
    <h3>Enter QR ID</h3>

    <form action="GetQrDetailsServlet" method="post">
        <label for="qrId">QR ID:</label>
        <input type="text" id="qrId" name="qrId" required>
        <button type="submit">Fetch Details</button>
    </form>
</body>
</html>
