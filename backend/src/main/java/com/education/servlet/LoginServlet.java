package com.education.servlet;

import com.education.dao.UserDAO;
import com.education.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * LoginServlet
 * 
 * This servlet handles user authentication via POST /api/login
 * 
 * KEY CONCEPTS DEMONSTRATED:
 * 1. Session Management: Creating and storing session attributes
 * 2. Cookies: Creating and sending cookies to client
 * 3. Authentication: Validating user credentials
 * 
 * SESSIONS:
 * - Sessions allow the server to maintain state between HTTP requests
 * - Each user gets a unique session ID stored in a cookie (JSESSIONID)
 * - Session attributes (like user data) persist across requests
 * - Sessions expire after a timeout period (configured in web.xml)
 * 
 * COOKIES:
 * - Cookies are small pieces of data stored on the client browser
 * - Sent automatically with each request to the same domain
 * - Used for session IDs, preferences, tracking
 * - Can be temporary (session cookies) or persistent (expiration date)
 */
public class LoginServlet extends HttpServlet {
    
    private UserDAO userDAO;
    
    /**
     * init() - Servlet Lifecycle Method
     */
    @Override
    public void init() throws ServletException {
        super.init();
        userDAO = new UserDAO();
        System.out.println("LoginServlet initialized!");
    }
    
    /**
     * doGet() - Handle HTTP GET requests
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        
        PrintWriter out = response.getWriter();
        out.print("{\"success\": false, \"message\": \"GET method not allowed. Use POST.\"}");
        out.flush();
    }
    
    /**
     * doPost() - Handle HTTP POST requests for login
     * 
     * PROCESS:
     * 1. Read email and password from request
     * 2. Validate input
     * 3. Find user by email
     * 4. Verify password (in production, use password hashing!)
     * 5. Create session and store user data
     * 6. Optionally create cookies
     * 7. Send response (JSON for API calls, redirect for JSP form submissions)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Detect if this is a form submission from JSP or API call from React
        // Check Accept header - if it contains "application/json", it's an API call
        String acceptHeader = request.getHeader("Accept");
        boolean isApiCall = acceptHeader != null && acceptHeader.contains("application/json");
        
        try {
            // STEP 1: Read form parameters
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            
            // STEP 2: Validate input
            if (email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
                
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().print("{\"success\": false, \"message\": \"Email and password are required.\"}");
                } else {
                    // Form submission - redirect to login page with error
                    request.getSession().setAttribute("errorMessage", "Email and password are required.");
                    response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
                }
                return;
            }
            
            // STEP 3: Find user by email
            User user = userDAO.findByEmail(email.trim());
            
            // STEP 4: Verify credentials
            if (user == null || !password.equals(user.getPassword())) {
                // User not found or password doesn't match
                // IMPORTANT: In production, passwords should be hashed!
                // Never store plain passwords - use BCrypt, Argon2, etc.
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().print("{\"success\": false, \"message\": \"Invalid email or password.\"}");
                } else {
                    // Form submission - redirect to login page with error
                    request.getSession().setAttribute("errorMessage", "Invalid email or password.");
                    response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
                }
                return;
            }
            
            // STEP 5: Create/Get HTTP Session
            // getSession(true) creates a new session if one doesn't exist
            // getSession(false) returns null if no session exists
            HttpSession session = request.getSession(true);
            
            // Store user information in session attributes
            // Session attributes are available across all requests for this user
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getName());
            session.setAttribute("userEmail", user.getEmail());
            
            // Set session timeout (optional - can also be set in web.xml)
            // Timeout in seconds (30 minutes = 1800 seconds)
            session.setMaxInactiveInterval(30 * 60);
            
            System.out.println("Session created: " + session.getId());
            System.out.println("User logged in: " + user.getEmail());
            
            // STEP 6: Create Cookies (Optional)
            // Cookies are stored on the client browser and sent with each request
            
            // Example 1: User preference cookie
            Cookie userCookie = new Cookie("userEmail", user.getEmail());
            userCookie.setMaxAge(60 * 60 * 24); // 24 hours
            userCookie.setPath("/"); // Available across entire application
            // userCookie.setHttpOnly(true); // Prevents JavaScript access (security)
            response.addCookie(userCookie);
            
            // STEP 7: Send response
            if (isApiCall) {
                // API call - return JSON
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().print("{" +
                        "\"success\": true, " +
                        "\"message\": \"Login successful.\", " +
                        "\"user\": {" +
                        "\"id\": " + user.getId() + ", " +
                        "\"name\": \"" + user.getName() + "\", " +
                        "\"email\": \"" + user.getEmail() + "\"" +
                        "}" +
                        "}");
            } else {
                // Form submission - redirect to home page
                // Clear any error messages
                session.removeAttribute("errorMessage");
                response.sendRedirect(request.getContextPath() + "/jsp/home.jsp");
            }
            
        } catch (Exception e) {
            System.err.println("Error in LoginServlet: " + e.getMessage());
            e.printStackTrace();
            
            if (isApiCall) {
                // API call - return JSON
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().print("{\"success\": false, \"message\": \"An error occurred: " + e.getMessage() + "\"}");
            } else {
                // Form submission - redirect to login page with error
                request.getSession().setAttribute("errorMessage", "An error occurred: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            }
        }
    }
    
    /**
     * destroy() - Servlet Lifecycle Method
     */
    @Override
    public void destroy() {
        System.out.println("LoginServlet destroyed!");
    }
}

