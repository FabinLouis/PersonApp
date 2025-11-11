<%@page import="com.personapp.PersonDAO"%>
<%@page import="com.personapp.Person"%>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <style>
        body {
            font-family: Arial;
            background-color: #f9f9f9;
            padding: 40px;
        }
        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        th, td {
            padding: 12px;
            border: 1px solid #ccc;
            text-align: center;
        }
        th {
            background-color: #2c3e50;
            color: white;
        }
        img {
            border-radius: 8px;
            box-shadow: 0 0 5px rgba(0,0,0,0.2);
        }
    </style>
</head>
<body>
    <h2 style="text-align:center;">All Persons</h2>
    <table>
        <tr>
            <th>Name</th>
            <th>Age</th>
            <th>Image</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="person" items="${persons}">
            <tr>
                <td>${person.name}</td>
                <td>${person.age}</td>
                <td>
                    <c:choose>
                        <c:when test="${not empty person.imageFilename}">
                            <img src="<c:url value='${person.imageFilename}' />" width="150" height="150" />
                        </c:when>
                        <c:otherwise>
                            <span>No image</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/editPerson?id=${person.id}">Update</a> |
                    <a href="${pageContext.request.contextPath}/deletePerson?id=${person.id}" 
                       onclick="return confirm('Are you sure you want to delete this person?');">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
