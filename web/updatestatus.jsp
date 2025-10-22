<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Update Address Status</title>
  <link href="https://fonts.googleapis.com/css2?family=Segoe+UI:wght@400;700&display=swap" rel="stylesheet">
  <style>
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
    }

    body {
      font-family: 'Segoe UI', sans-serif;
      background: linear-gradient(135deg, #2b2bd8, #00c6ff);
      height: 100vh;
      display: flex;
    }

    .left {
      width: 50%;
      background: url('images/update.webp') center center no-repeat;
      background-size: cover;
      border-top-right-radius: 20px;
      border-bottom-right-radius: 20px;
    }

    .right {
      width: 50%;
      display: flex;
      justify-content: center;
      align-items: center;
      padding: 40px;
    }

    .form-box {
      background: rgba(255, 255, 255, 0.12);
      backdrop-filter: blur(10px);
      border-radius: 16px;
      padding: 30px;
      color: #fff;
      box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
      width: 100%;
      max-width: 400px;
    }

    .form-box h2 {
      margin-bottom: 20px;
      font-size: 28px;
      font-weight: bold;
      text-align: center;
    }

    label {
      display: block;
      margin-bottom: 6px;
      font-weight: 500;
    }

    input, select {
      width: 100%;
      padding: 12px;
      margin-bottom: 15px;
      border-radius: 8px;
      border: none;
      outline: none;
      font-size: 15px;
    }

    button {
      width: 100%;
      padding: 12px;
      background-color: #00bfff;
      color: white;
      border: none;
      border-radius: 8px;
      font-weight: bold;
      font-size: 16px;
      cursor: pointer;
      transition: background 0.3s ease;
    }

    button:hover {
      background-color: #009acd;
    }

    @media (max-width: 768px) {
      body {
        flex-direction: column;
      }

      .left, .right {
        width: 100%;
        height: 50vh;
      }

      .left {
        border-radius: 0;
      }

      .form-box {
        margin-top: 20px;
      }
    }
  </style>
</head>
<body>
  <div class="left"></div>

  <div class="right">
    <div class="form-box">
      <h2>Update Address Status</h2>
      <form action="UpdateStatusServlet" method="post">
        <label for="qrId">QR Code ID</label>
        <select id="qrId" name="qrId" required>
          <%
            try {
                String jdbcUrl = "jdbc:oracle:thin:@localhost:1521:xe";
                String dbUsername = "system";
                String dbPassword = "priya1406";

                Connection connection = DriverManager.getConnection(jdbcUrl, dbUsername, dbPassword);
                Statement statement = connection.createStatement();

                ResultSet rs = statement.executeQuery("SELECT qr_id FROM tracking_address");

                while (rs.next()) {
                    long qrId = rs.getLong("qr_id");
          %>
                    <option value="<%= qrId %>"><%= qrId %></option>
          <%
                }
                connection.close();
            } catch (SQLException e) {
                out.println("<option>Error loading IDs</option>");
            }
          %>
        </select>

        <label for="status">Status</label>
        <input type="text" id="status" name="status" placeholder="Enter status" required autocomplete="off">

        <label for="location">Location</label>
        <input type="text" id="location" name="location" placeholder="Enter location" required autocomplete="off">

        <button type="submit">Update Status</button>
      </form>
    </div>
  </div>
</body>
</html>
