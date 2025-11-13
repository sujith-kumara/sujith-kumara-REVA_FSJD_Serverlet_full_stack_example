<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!--
    JSP - Login Page
    
    This page demonstrates:
    - JSTL conditional rendering
    - Form submission handling
    - Accessing request parameters
    - Session checking
-->

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Servlet Demo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 500px;
            margin: 50px auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .form-container {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            margin-bottom: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            color: #555;
            font-weight: bold;
        }
        input[type="email"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        button {
            width: 100%;
            padding: 12px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        button:hover {
            background-color: #218838;
        }
        .error {
            color: red;
            margin-top: 10px;
            padding: 10px;
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            border-radius: 4px;
        }
        .link {
            text-align: center;
            margin-top: 15px;
        }
        .link a {
            color: #007bff;
            text-decoration: none;
        }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>User Login</h2>
        
        <c:if test="${not empty sessionScope.userId}">
            <div style="background: #d4edda; color: #155724; padding: 10px; border-radius: 4px; margin-bottom: 15px;">
                You are already logged in as: <c:out value="${sessionScope.userName}" />
                <br>
                <a href="${pageContext.request.contextPath}/jsp/home.jsp">Go to Home</a> | 
                <a href="${pageContext.request.contextPath}/api/logout">Logout</a>
            </div>
        </c:if>
        
        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="error">
                <c:out value="${sessionScope.errorMessage}" />
            </div>
            <c:remove var="errorMessage" scope="session" />
        </c:if>
        
        <form action="${pageContext.request.contextPath}/api/login" method="POST">
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" required 
                       value="<c:out value='${param.email}' />" 
                       placeholder="Enter your email" />
            </div>
            
            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required 
                       placeholder="Enter your password" />
            </div>
            
            <button type="submit">Login</button>
        </form>
        
        <div class="link">
            <a href="${pageContext.request.contextPath}/jsp/register.jsp">Don't have an account? Register</a>
        </div>
        
        <c:if test="${not empty cookie.userEmail}">
            <p style="font-size: 12px; color: #999; margin-top: 20px;">
                Last login: <c:out value="${cookie.userEmail.value}" />
            </p>
        </c:if>
    </div>
</body>
</html>

