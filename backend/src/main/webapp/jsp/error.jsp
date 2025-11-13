<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!--
    JSP - Error Page
    
    This is a generic error page that can be used to display error messages.
    In web.xml, you can configure this as the default error page.
-->

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Servlet Demo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 50px auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .error-container {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            text-align: center;
        }
        h1 {
            color: #dc3545;
            font-size: 48px;
            margin: 0;
        }
        h2 {
            color: #333;
            margin-top: 10px;
        }
        .error-message {
            background: #f8d7da;
            color: #721c24;
            padding: 15px;
            border-radius: 4px;
            margin: 20px 0;
            text-align: left;
        }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin: 10px 5px;
        }
        .btn:hover {
            background-color: #0056b3;
        }
        .info {
            margin-top: 20px;
            padding: 15px;
            background: #e7f3ff;
            border-left: 4px solid #007bff;
            text-align: left;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <h1>⚠️</h1>
        <h2>An Error Occurred</h2>
        
        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                <strong>Error:</strong><br>
                <c:out value="${errorMessage}" />
            </div>
        </c:if>
        
        <c:if test="${not empty errorCode}">
            <div class="error-message">
                <strong>Error Code:</strong> <c:out value="${errorCode}" />
            </div>
        </c:if>
        
        <c:if test="${not empty exception}">
            <div class="info">
                <strong>Exception Details:</strong><br>
                <c:out value="${exception.message}" />
            </div>
        </c:if>
        
        <div style="margin-top: 30px;">
            <a href="${pageContext.request.contextPath}/jsp/login.jsp" class="btn">Go to Login</a>
            <a href="${pageContext.request.contextPath}/jsp/register.jsp" class="btn">Go to Register</a>
            <a href="javascript:history.back()" class="btn" style="background-color: #6c757d;">Go Back</a>
        </div>
        
        <div class="info">
            <strong>What is this page?</strong><br>
            This is an error page that displays when something goes wrong in the application.
            Error pages can be configured in web.xml using &lt;error-page&gt; tags.
        </div>
    </div>
</body>
</html>

