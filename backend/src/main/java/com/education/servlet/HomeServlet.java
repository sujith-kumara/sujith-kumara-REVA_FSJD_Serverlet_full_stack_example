package com.education.servlet;

import com.education.dao.UserDAO;
import com.education.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * HomeServlet
 * 
 * This servlet handles GET /api/home requests.
 * It is a SESSION-PROTECTED resource - users must be logged in to access it.
 * 
 * SESSION PROTECTION:
 * - Check if session exists
 * - Verify session contains user authentication data
 * - If not authenticated, return 401 Unauthorized
 * - If authenticated, return protected data
 * 
 * This demonstrates how to protect resources that require authentication.
 */
public class HomeServlet extends HttpServlet {
    
    private UserDAO userDAO;
    
    /**
     * init() - Servlet Lifecycle Method
     */
    @Override
    public void init() throws ServletException {
        super.init();
        userDAO = new UserDAO();
        System.out.println("HomeServlet initialized!");
    }
    
    /**
     * doGet() - Handle HTTP GET requests
     * 
     * This method returns user's home page data.
     * It demonstrates session validation and accessing session attributes.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Enable CORS
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        
        PrintWriter out = response.getWriter();
        
        try {
            // STEP 1: Get the current session
            // getSession(false) returns null if no session exists
            // getSession(true) would create a new session, but we don't want that here
            HttpSession session = request.getSession(false);
            
            // STEP 2: Check if session exists and contains user data
            // This is our session validation - user must be logged in
            if (session == null) {
                // No session exists - user is not logged in
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                out.print("{\"success\": false, \"message\": \"Not authenticated. Please login first.\"}");
                out.flush();
                return;
            }
            
            // Get user ID from session attributes
            // This was set during login in LoginServlet
            Integer userId = (Integer) session.getAttribute("userId");
            
            if (userId == null) {
                // Session exists but doesn't contain user data - invalid session
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                out.print("{\"success\": false, \"message\": \"Invalid session. Please login again.\"}");
                out.flush();
                return;
            }
            
            // STEP 3: User is authenticated - get user data
            // Option 1: Use data from session (faster, no DB query)
            String userName = (String) session.getAttribute("userName");
            String userEmail = (String) session.getAttribute("userEmail");
            
            // Option 2: Fetch fresh data from database (more accurate, slower)
            // User user = userDAO.findById(userId);
            // Use this if you need the latest data from database
            
            // STEP 4: Read cookies (optional demonstration)
            // Cookies are sent automatically with each request
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            String userEmailFromCookie = null;
            
            if (cookies != null) {
                for (javax.servlet.http.Cookie cookie : cookies) {
                    if (cookie.getName().equals("userEmail")) {
                        userEmailFromCookie = cookie.getValue();
                        break;
                    }
                }
            }
            
            // STEP 5: Send protected data
            response.setStatus(HttpServletResponse.SC_OK);
            out.print("{" +
                    "\"success\": true, " +
                    "\"message\": \"Welcome to your home page!\", " +
                    "\"user\": {" +
                    "\"id\": " + userId + ", " +
                    "\"name\": \"" + userName + "\", " +
                    "\"email\": \"" + userEmail + "\"" +
                    "}, " +
                    "\"sessionId\": \"" + session.getId() + "\", " +
                    "\"cookieEmail\": \"" + (userEmailFromCookie != null ? userEmailFromCookie : "none") + "\"" +
                    "}");
            
            System.out.println("Home page accessed by user: " + userId);
            
        } catch (Exception e) {
            System.err.println("Error in HomeServlet: " + e.getMessage());
            e.printStackTrace();
            
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"success\": false, \"message\": \"An error occurred: " + e.getMessage() + "\"}");
        } finally {
            out.flush();
        }
    }
    
    /**
     * doPost() - Handle HTTP POST requests
     * 
     * For this example, we don't allow POST requests to home.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        
        PrintWriter out = response.getWriter();
        out.print("{\"success\": false, \"message\": \"POST method not allowed.\"}");
        out.flush();
    }
    
    /**
     * destroy() - Servlet Lifecycle Method
     */
    @Override
    public void destroy() {
        System.out.println("HomeServlet destroyed!");
    }
}

