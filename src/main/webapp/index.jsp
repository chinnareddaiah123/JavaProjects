<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background-color: #fff;
            border: 2px solid #000;
            padding: 50px;
            width: 500px;
            text-align: center;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            border-radius: 10px;
        }

        h1 {
            margin-bottom: 40px;
            color: #222;
        }

        .button-container {
            display: flex;
            justify-content: center;
            gap: 40px;
        }

        .btn {
            padding: 12px 40px;
            font-size: 16px;
            border: 2px solid #000;
            background-color: white;
            cursor: pointer;
            transition: all 0.3s ease;
            border-radius: 5px;
        }

        .btn:hover {
            background-color: #007bff;
            color: white;
            border-color: #007bff;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>WELCOME TO STUDENT MANAGEMENT SYSTEM</h1>
        <div class="button-container">
            <form action="registrationpage" method="get">
                <button type="submit" class="btn">Registration</button>
            </form>
            <form action="loginPage" method="get">
                <button type="submit" class="btn">Login</button>
            </form>
        </div>
    </div>
</body>
</html>
