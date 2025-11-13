<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!--
    JSP - Home Page (Session-Protected)
    
    This page demonstrates:
    - Session validation
    - Accessing session attributes
    - JSTL conditional rendering
    - JSTL forEach for iterating
-->

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - Servlet Demo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 50px auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            margin-bottom: 10px;
        }
        .welcome {
            background: #d4edda;
            color: #155724;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
        }
        .user-info {
            background: #f8f9fa;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
        }
        .user-info p {
            margin: 5px 0;
        }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            background-color: #dc3545;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin-top: 10px;
        }
        .btn:hover {
            background-color: #c82333;
        }
        .info-box {
            background: #e7f3ff;
            padding: 15px;
            border-left: 4px solid #007bff;
            margin-top: 20px;
        }
        .info-box h3 {
            margin-top: 0;
            color: #004085;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #007bff;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <c:choose>
            <c:when test="${empty sessionScope.userId}">
                <div class="welcome" style="background: #f8d7da; color: #721c24;">
                    <h2>Access Denied</h2>
                    <p>You must be logged in to access this page.</p>
                    <a href="${pageContext.request.contextPath}/jsp/login.jsp" class="btn" style="background-color: #007bff;">
                        Go to Login
                    </a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="welcome">
                    <h1>Welcome, <c:out value="${sessionScope.userName}" />!</h1>
                    <p>You have successfully logged in.</p>
                </div>
                
                <div class="user-info">
                    <h3>Your Session Information</h3>
                    <p><strong>User ID:</strong> <c:out value="${sessionScope.userId}" /></p>
                    <p><strong>Name:</strong> <c:out value="${sessionScope.userName}" /></p>
                    <p><strong>Email:</strong> <c:out value="${sessionScope.userEmail}" /></p>
                    <p><strong>Session ID:</strong> <c:out value="${pageContext.session.id}" /></p>
                </div>
                
                <a href="${pageContext.request.contextPath}/api/logout" class="btn">Logout</a>
                
                <div class="info-box">
                    <h3>What's happening here?</h3>
                    <ul>
                        <li><strong>Session:</strong> Your session contains your user ID, name, and email.</li>
                        <li><strong>Session ID:</strong> A unique identifier for your session (stored in JSESSIONID cookie).</li>
                        <li><strong>Session Scope:</strong> Data in session is available across all pages until you logout or session expires.</li>
                        <li><strong>Protection:</strong> This page is protected - only logged-in users can access it.</li>
                    </ul>
                </div>
                
                <div class="user-info" style="margin-top: 20px;">
                    <h3>Cookies</h3>
                    <c:choose>
                        <c:when test="${not empty cookie.userEmail}">
                            <p><strong>User Email Cookie:</strong> <c:out value="${cookie.userEmail.value}" /></p>
                            <p><strong>Cookie Max Age:</strong> <c:out value="${cookie.userEmail.maxAge}" /> seconds</p>
                        </c:when>
                        <c:otherwise>
                            <p>No user email cookie found.</p>
                        </c:otherwise>
                    </c:choose>
                </div>
                
                <c:if test="${not empty cookie}">
                    <div class="info-box" style="margin-top: 20px;">
                        <h3>All Cookies</h3>
                        <table>
                            <tr>
                                <th>Cookie Name</th>
                                <th>Cookie Value</th>
                            </tr>
                            <c:forEach var="cookieEntry" items="${cookie}">
                                <tr>
                                    <td><c:out value="${cookieEntry.key}" /></td>
                                    <td><c:out value="${cookieEntry.value.value}" /></td>
                                </tr>
                            </c:forEach>
                        </table>
                    </div>
                </c:if>
                
                <div class="user-info" style="margin-top: 20px;">
                    <h3>Session Statistics</h3>
                    <jsp:useBean id="creationDate" class="java.util.Date" />
                    <jsp:setProperty name="creationDate" property="time" value="${pageContext.session.creationTime}" />
                    <jsp:useBean id="lastAccessedDate" class="java.util.Date" />
                    <jsp:setProperty name="lastAccessedDate" property="time" value="${pageContext.session.lastAccessedTime}" />
                    <p><strong>Creation Time:</strong> 
                        <fmt:formatDate value="${creationDate}" 
                                      type="both" 
                                      dateStyle="medium" 
                                      timeStyle="medium" />
                    </p>
                    <p><strong>Last Accessed:</strong> 
                        <fmt:formatDate value="${lastAccessedDate}" 
                                      type="both" 
                                      dateStyle="medium" 
                                      timeStyle="medium" />
                    </p>
                    <p><strong>Max Inactive Interval:</strong> 
                        <c:out value="${pageContext.session.maxInactiveInterval}" /> seconds 
                        (<fmt:formatNumber value="${pageContext.session.maxInactiveInterval / 60}" 
                                         pattern="#.##" /> minutes)
                    </p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>

