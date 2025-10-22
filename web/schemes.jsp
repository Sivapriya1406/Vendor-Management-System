<%@ page import="java.sql.*, java.util.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Postal Schemes</title>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background-image: url("images/scheme.jpeg");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            height: 100vh;
            color: #fff;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column;
            text-align: center;
        }

        h2 {
            margin-bottom: 30px;
            font-size: 32px;
            color: #fff;
        }

        .container {
            background: rgba(255, 255, 255, 0.2);
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0px 0px 20px rgba(0, 0, 0, 0.3);
            width: 90%;
            max-width: 400px;
            text-align: left;
        }

        label {
            font-size: 18px;
            font-weight: bold;
            color: #fff;
        }

        select {
            width: 100%;
            padding: 12px;
            font-size: 16px;
            margin-top: 10px;
            border-radius: 6px;
            border: none;
            background: #fff;
            color: #333;
        }

        button {
            width: 100%;
            padding: 12px;
            font-size: 16px;
            margin-top: 20px;
            border: none;
            border-radius: 6px;
            background: #0084ff;
            color: white;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        button:hover {
            background: #005bb5;
        }

        @media (max-width: 500px) {
            h2 {
                font-size: 24px;
            }

            .container {
                padding: 20px;
            }
        }
    </style>
</head>
<body>

    <h2>Welcome to Postal Schemes</h2>

    <div class="container">
        <label for="language">Choose Your Language:</label>
        <select id="language">
            <option value="english.html">English</option>
            <option value="tamil.html">தமிழ் (Tamil)</option>
        </select>

        <button id="go">Proceed</button>
    </div>

    <script>
        $(document).ready(function(){
            $("#go").click(function(){
                var selectedLang = $("#language").val();
                if (selectedLang) {
                    $("body").fadeOut(500, function() {
                        window.location.href = selectedLang;
                    });
                }
            });
        });
    </script>

</body>
</html>
