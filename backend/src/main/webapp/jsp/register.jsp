<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!--
    JSP (JavaServer Pages) - Register Page
    
    JSP allows you to embed Java code in HTML pages.
    The server processes JSP and generates HTML that is sent to the browser.
    
    JSP DIRECTIVES:
    - @page: Sets page properties (language, contentType, encoding)
    - @include: Includes another JSP file
    - @taglib: Includes tag libraries (like JSTL)
    
    JSTL (JavaServer Pages Standard Tag Library):
    - Provides standard tags for common tasks
    - Core tags: c:if, c:forEach, c:set
    - Format tags: fmt:formatDate, fmt:formatNumber
    - SQL tags: sql:query, sql:update
-->

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - Servlet Demo</title>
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
        input[type="text"],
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
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        button:hover {
            background-color: #0056b3;
        }
        .error {
            color: red;
            margin-top: 10px;
        }
        .success {
            color: green;
            margin-top: 10px;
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
        <h2>User Registration</h2>
        
        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="error">
                <c:out value="${sessionScope.errorMessage}" />
            </div>
            <c:remove var="errorMessage" scope="session" />
        </c:if>
        
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="success">
                <c:out value="${sessionScope.successMessage}" />
            </div>
            <c:remove var="successMessage" scope="session" />
        </c:if>
        
        <form action="${pageContext.request.contextPath}/api/register" method="POST">
            <div class="form-group">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name" required 
                       value="<c:out value='${param.name}' />" />
            </div>
            
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" required 
                       value="<c:out value='${param.email}' />" />
            </div>
            
            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required />
            </div>
            
            <button type="submit">Register</button>
        </form>
        
        <div class="link">
            <a href="${pageContext.request.contextPath}/jsp/login.jsp">Already have an account? Login</a>
        </div>
    </div>
</body>
</html>

