<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ page import="java.sql.Connection, java.sql.DriverManager, java.sql.Statement, java.sql.SQLException" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Enter Address</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(to right, #d9e4f5, #f8fbff);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            height: 100vh;
            margin: 0;
        }

        header {
            width: 100%;
            background: #3366cc;
            padding: 20px 0;
            text-align: center;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }

        header h1 {
            color: #fff;
            margin: 0;
            font-size: 2rem;
        }

        .form-container {
            max-width: 500px;
            width: 90%;
            background: #ffffff;
            padding: 35px 30px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);
            margin-top: 30px;
        }

        .form-container h2 {
            color: #2c3e50;
            font-size: 1.7rem;
            margin-bottom: 25px;
            text-align: center;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            font-weight: 600;
            display: block;
            margin-bottom: 8px;
            color: #2c3e50;
        }

        .form-group textarea {
            width: 100%;
            padding: 14px;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 1rem;
            resize: vertical;
            min-height: 80px;
            color: #333;
            background-color: #f9f9f9;
        }

        .form-group button {
            width: 100%;
            padding: 14px;
            background: #3366cc;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 1rem;
            font-weight: 600;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        .form-group button:hover {
            background: #254ba0;
        }

        .error {
            background: #ff4d4f;
            padding: 10px;
            border-radius: 6px;
            color: white;
            margin-bottom: 15px;
            text-align: center;
        }

        footer {
            margin-top: 40px;
            text-align: center;
            color: #555;
            font-size: 0.9rem;
        }
    </style>
</head>
<body>
    <header>
        <h1>Enter Address</h1>
    </header>

    <div class="form-container">
        <h2>Address Form</h2>
        <% if (request.getAttribute("error") != null) { %>
            <div class="error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>
        <form action="GenerateQRCodeServlet" method="post">
            <div class="form-group">
                <label for="address">Enter the Address</label>
                <textarea id="address" name="address" placeholder="Enter the address here..." required></textarea>
            </div>
            <div class="form-group">
                <button type="submit">Generate QR Code</button>
            </div>
        </form>
    </div>

    <footer>
        <p>&copy; 2025 Modern Postal Service. All rights reserved.</p>
    </footer>
</body>
</html>
