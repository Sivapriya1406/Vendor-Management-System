<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>User Dashboard</title>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;700&display=swap" rel="stylesheet">
  <style>
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
    }

    body {
      font-family: 'Poppins', sans-serif;
      background: linear-gradient(to right, #00c6ff, #0072ff);
      height: 100vh;
      display: flex;
      flex-direction: row;
    }

    .left {
      width: 50%;
      background: url("images/status.jpg") center center no-repeat;
      background-size: cover;
     
      
      box-shadow: inset -5px 0 20px rgba(0, 0, 0, 0.3);
    }

    .right {
      width: 50%;
      display: flex;
      justify-content: center;
      align-items: center;
      padding: 40px;
    }

    .dashboard-container {
      background: rgba(255, 255, 255, 0.15);
      backdrop-filter: blur(14px);
      border-radius: 20px;
      padding: 35px 40px;
      color: #fff;
      width: 100%;
      max-width: 430px;
      box-shadow: 0 8px 32px rgba(0, 0, 0, 0.35);
      animation: fadeInUp 0.8s ease-in-out;
    }

    h1 {
      font-size: 30px;
      margin-bottom: 22px;
      font-weight: 700;
    }

    form {
      margin-bottom: 24px;
    }

    label {
      display: block;
      margin-bottom: 10px;
      font-size: 15px;
    }

    input[type="text"] {
      width: 100%;
      padding: 13px;
      border-radius: 10px;
      border: none;
      outline: none;
      font-size: 15px;
      margin-bottom: 20px;
    }

    input[type="text"]:focus {
      border: 2px solid #00bfff;
    }

    button {
      width: 100%;
      padding: 13px;
      background: #00bfff;
      border: none;
      border-radius: 10px;
      font-size: 16px;
      font-weight: bold;
      color: white;
      cursor: pointer;
      transition: transform 0.2s ease-in-out, background 0.3s ease-in-out;
    }

    button:hover {
      background: #009acd;
      transform: scale(1.03);
    }

    .links-container {
      margin-top: 18px;
      text-align: center;
    }

    .links-container a {
      display: inline-block;
      background-color: #00bfff;
      color: #ffffff;
      padding: 10px 16px;
      border-radius: 8px;
      font-size: 14px;
      text-decoration: none;
      font-weight: 600;
      margin: 6px;
      transition: transform 0.2s ease-in-out, background 0.3s;
    }

    .links-container a:hover {
      background-color: #008cba;
      transform: scale(1.05);
    }

    @media (max-width: 768px) {
      body {
        flex-direction: column;
      }

      .left, .right {
        width: 100%;
        height: 50vh;
        border-radius: 0;
      }

      .dashboard-container {
        margin-top: 20px;
      }
    }

    @keyframes fadeInUp {
      0% {
        opacity: 0;
        transform: translateY(40px);
      }
      100% {
        opacity: 1;
        transform: translateY(0);
      }
    }
  </style>
</head>
<body>

  <div class="left"></div>

  <div class="right">
    <div class="dashboard-container">
      <h1>Welcome!</h1>
      <form action="CheckStatusServlet" method="post">
        <label for="qrId">Enter Article ID:</label>
        <input type="text" id="qrId" name="qrId" placeholder="Enter your Article ID" required>
        <button type="submit">Check Status</button>
      </form>

      <div class="links-container">
        <a href="aadhar.html">Aadhaar Service</a>
        <a href="schemes.jsp">Scheme Service</a>
      </div>
    </div>
  </div>

</body>
</html>
