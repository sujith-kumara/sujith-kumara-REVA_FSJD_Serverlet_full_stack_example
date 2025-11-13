package com.education.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * LogoutServlet
 * 
 * This servlet handles user logout via GET /api/logout
 * 
 * KEY CONCEPTS DEMONSTRATED:
 * 1. Session Invalidation: Destroying the session to logout
 * 2. Cookie Removal: Clearing authentication cookies
 * 
 * LOGOUT PROCESS:
 * 1. Get the current session
 * 2. Invalidate the session (destroy it)
 * 3. Clear/expire related cookies
 * 4. Send success response
 */
public class LogoutServlet extends HttpServlet {
    
    /**
     * init() - Servlet Lifecycle Method
     */
    @Override
    public void init() throws ServletException {
        super.init();
        System.out.println("LogoutServlet initialized!");
    }
    
    /**
     * doGet() - Handle HTTP GET requests for logout
     * 
     * Logout is typically done via GET request.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Detect if this is an API call from React or a JSP link click
        // Check Accept header - if it contains "application/json", it's an API call
        String acceptHeader = request.getHeader("Accept");
        boolean isApiCall = acceptHeader != null && acceptHeader.contains("application/json");
        
        try {
            // STEP 1: Get the current session
            HttpSession session = request.getSession(false);
            
            // STEP 2: Invalidate the session if it exists
            // invalidate() destroys the session and all its attributes
            if (session != null) {
                String sessionId = session.getId();
                session.invalidate(); // Destroy the session
                System.out.println("Session invalidated: " + sessionId);
            }
            
            // STEP 3: Clear cookies
            // Get all cookies from the request
            Cookie[] cookies = request.getCookies();
            
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    // Find cookies we want to remove
                    if (cookie.getName().equals("userEmail") || 
                        cookie.getName().equals("rememberMe")) {
                        
                        // To delete a cookie, set its max age to 0
                        cookie.setMaxAge(0);
                        cookie.setPath("/");
                        cookie.setValue("");
                        
                        // Add the cookie back to response
                        // The browser will delete it because maxAge is 0
                        response.addCookie(cookie);
                    }
                }
            }
            
            // STEP 4: Send response
            if (isApiCall) {
                // API call - return JSON
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().print("{\"success\": true, \"message\": \"Logged out successfully.\"}");
            } else {
                // JSP link click - redirect to login page
                response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            }
            
            System.out.println("User logged out successfully.");
            
        } catch (Exception e) {
            System.err.println("Error in LogoutServlet: " + e.getMessage());
            e.printStackTrace();
            
            if (isApiCall) {
                // API call - return JSON
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().print("{\"success\": false, \"message\": \"An error occurred: " + e.getMessage() + "\"}");
            } else {
                // JSP link click - redirect to login page even on error
                response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            }
        }
    }
    
    /**
     * doPost() - Handle HTTP POST requests for logout
     * 
     * Some applications prefer POST for logout (more secure).
     * Both GET and POST can work for logout.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Reuse the same logic as doGet()
        doGet(request, response);
    }
    
    /**
     * destroy() - Servlet Lifecycle Method
     */
    @Override
    public void destroy() {
        System.out.println("LogoutServlet destroyed!");
    }
}

