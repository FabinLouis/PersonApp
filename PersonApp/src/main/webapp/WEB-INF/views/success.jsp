<html>
<head>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f8ff;
            text-align: center;
            padding-top: 100px;
        }

        h2 {
            color: #2e8b57;
            font-size: 24px;
        }

        a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #2e8b57;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }

        a:hover {
            background-color: #246b45;
        }
    </style>
</head>
<body>
    <h2>Person added successfully!</h2>
    <a href="${pageContext.request.contextPath}/">Add another</a>
    <a href="${pageContext.request.contextPath}/viewAll">View All Persons</a>
</body>
</html>
