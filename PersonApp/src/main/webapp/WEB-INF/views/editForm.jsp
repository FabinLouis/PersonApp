<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Edit Person</title>
    <style>
        .form-container {
            max-width: 400px;
            margin: 40px auto;
            padding: 20px 30px;
            background-color: #f9f9f9;
            border: 1px solid #ddd;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            font-family: Arial, sans-serif;
        }

        .form-container h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        .form-container label {
            display: block;
            margin-top: 15px;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }

        .form-container input[type="text"],
        .form-container input[type="number"] {
            width: 100%;
            padding: 8px 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        .form-container input[type="submit"] {
            margin-top: 20px;
            width: 100%;
            padding: 10px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
        }

        .form-container input[type="submit"]:hover {
            background-color: #218838;
        }

        .form-container a {
            display: block;
            margin-top: 15px;
            text-align: center;
            color: #007bff;
            text-decoration: none;
        }

        .form-container a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
   <div class="form-container">
    <h2>Edit Person</h2>
    <form:form method="POST" action="${pageContext.request.contextPath}/update" modelAttribute="person" enctype="multipart/form-data">
        <form:hidden path="id" />

        <label for="name">Name:</label>
        <form:input path="name" id="name" />

        <label for="age">Age:</label>
        <form:input path="age" id="age" />

        <c:if test="${not empty person.imagePath}">
            <label>Current Image:</label><br/>
            <img src="${pageContext.request.contextPath}/uploads/${person.imagePath}" width="100" height="100" alt="Person Image"/><br/>
        </c:if>

        <label for="imageFile">Upload New Image:</label>
        <input type="file" name="imageFile" accept="image/*" />

        <input type="submit" value="Update"/>
        <a href="${pageContext.request.contextPath}/viewAll">Back to List</a>
    </form:form>
</div>
</body>
</html>
