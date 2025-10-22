<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Login</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    background-image: url("images/loginback.webp");
    background-size: cover;       /* Cover entire viewport */
    background-position: center;  /* Center the image */
    background-repeat: no-repeat; /* No repetition */
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

/* Optional overlay for better readability */
body::before {
    content: "";
    position: fixed;
    top: 0; left: 0; right: 0; bottom: 0;
    background-color: rgba(0, 0, 0, 0.4); /* dark overlay */
    z-index: 0;
}

.login-container {
    background: #ffffffcc; /* semi-transparent white */
    padding: 20px 30px;
    border-radius: 10px;
    box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.3);
    width: 300px;
    position: relative; /* to be above overlay */
    z-index: 1;
}

        h2 {
            text-align: center;
            color: #333;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-size: 14px;
            color: #555;
        }
        input, select {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }
        button {
            width: 100%;
            background-color:#007BFF;
            color: white;
            border: none;
            padding: 10px 15px;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }
      
         button:hover {
    background-color: #0056b3;
      }

        .footer {
            text-align: center;
            margin-top: 15px;
            font-size: 12px;
            color: #777;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <a href="user_form.jsp">create account</a> 
        <h2>User Login</h2>
        <form action="LoginServlet" method="post">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <label for="role">Role:</label>
            <select id="role" name="role" required>
                <option value="">--Select Role--</option>
                <option value="user">User</option>
                <option value="admin">admin</option>
            </select>

            <button type="submit">Login</button>
        </form>
        <div class="footer">
            &copy; 2025 Modern Postal Service
        </div>
    </div>
</body>
</html>
