package com.education.servlet;

import com.education.dao.UserDAO;
import com.education.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * RegisterServlet
 * 
 * This servlet handles user registration via POST /api/register
 * 
 * SERVLET LIFECYCLE:
 * 1. init() - Called once when servlet is first loaded (one-time initialization)
 * 2. service() - Called for each request (delegates to doGet/doPost)
 * 3. destroy() - Called once when servlet is unloaded (cleanup)
 * 
 * HTTP METHODS:
 * - GET: Used to retrieve data (idempotent, can be cached)
 * - POST: Used to submit data (not idempotent, usually not cached)
 * 
 * HTTP REQUEST/RESPONSE:
 * - HttpServletRequest: Contains request data (parameters, headers, cookies)
 * - HttpServletResponse: Used to send response to client (status, headers, body)
 */
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO;
    
    /**
     * init() - Servlet Lifecycle Method
     * 
     * Called once when the servlet is first loaded into memory.
     * Used for one-time initialization (e.g., database connections, loading configs).
     * 
     * NOTE: In modern servlets, you might use @PostConstruct or dependency injection instead.
     */
    @Override
    public void init() throws ServletException {
        // Call parent init() first
        super.init();
        
        // Initialize the UserDAO
        // This creates an instance that we'll use for all requests
        userDAO = new UserDAO();
        
        System.out.println("RegisterServlet initialized!");
    }
    
    /**
     * doGet() - Handle HTTP GET requests
     * 
     * GET requests are typically used to retrieve data.
     * For registration, we might show a registration form.
     * 
     * In this case, we'll return an error since registration should use POST.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set response content type to JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Set HTTP status code to 405 Method Not Allowed
        response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
        
        // Get PrintWriter to write response
        PrintWriter out = response.getWriter();
        
        // Return JSON error message
        out.print("{\"success\": false, \"message\": \"GET method not allowed. Use POST.\"}");
        out.flush();
    }
    
    /**
     * doPost() - Handle HTTP POST requests
     * 
     * POST requests are used to submit data (like form submissions).
     * This is the main method for handling user registration.
     * 
     * PROCESS:
     * 1. Read form parameters from request
     * 2. Validate input
     * 3. Check if email already exists
     * 4. Create new user in database
     * 5. Send response (JSON for API calls, redirect for JSP form submissions)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Detect if this is a form submission from JSP or API call from React
        // Check Accept header - if it contains "application/json", it's an API call
        String acceptHeader = request.getHeader("Accept");
        boolean isApiCall = acceptHeader != null && acceptHeader.contains("application/json");
        
        try {
            // STEP 1: Read form parameters from request
            // getParameter() retrieves form data sent via POST
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            
            // STEP 2: Validate input
            // Check if required fields are provided
            if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
                
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    response.getWriter().print("{\"success\": false, \"message\": \"All fields are required.\"}");
                } else {
                    // Form submission - redirect to register page with error
                    request.getSession().setAttribute("errorMessage", "All fields are required.");
                    response.sendRedirect(request.getContextPath() + "/jsp/register.jsp");
                }
                return;
            }
            
            // STEP 3: Check if email already exists
            // Prevent duplicate accounts
            if (userDAO.emailExists(email)) {
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_CONFLICT);
                    response.getWriter().print("{\"success\": false, \"message\": \"Email already registered.\"}");
                } else {
                    // Form submission - redirect to register page with error
                    request.getSession().setAttribute("errorMessage", "Email already registered.");
                    response.sendRedirect(request.getContextPath() + "/jsp/register.jsp");
                }
                return;
            }
            
            // STEP 4: Create new user
            // Create User object with form data
            User newUser = new User(name.trim(), email.trim(), password);
            
            // Save to database
            boolean success = userDAO.createUser(newUser);
            
            // STEP 5: Send response
            if (success) {
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.getWriter().print("{\"success\": true, \"message\": \"User registered successfully.\"}");
                } else {
                    // Form submission - redirect to login page with success message
                    request.getSession().setAttribute("successMessage", "Registration successful! Please login.");
                    response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
                }
            } else {
                if (isApiCall) {
                    // API call - return JSON
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Access-Control-Allow-Origin", "*");
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    response.getWriter().print("{\"success\": false, \"message\": \"Registration failed. Please try again.\"}");
                } else {
                    // Form submission - redirect to register page with error
                    request.getSession().setAttribute("errorMessage", "Registration failed. Please try again.");
                    response.sendRedirect(request.getContextPath() + "/jsp/register.jsp");
                }
            }
            
        } catch (Exception e) {
            // Handle any unexpected errors
            System.err.println("Error in RegisterServlet: " + e.getMessage());
            e.printStackTrace();
            
            if (isApiCall) {
                // API call - return JSON
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Access-Control-Allow-Origin", "*");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().print("{\"success\": false, \"message\": \"An error occurred: " + e.getMessage() + "\"}");
            } else {
                // Form submission - redirect to register page with error
                request.getSession().setAttribute("errorMessage", "An error occurred: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/jsp/register.jsp");
            }
        }
    }
    
    /**
     * destroy() - Servlet Lifecycle Method
     * 
     * Called once when the servlet is being unloaded.
     * Used for cleanup (closing connections, releasing resources).
     */
    @Override
    public void destroy() {
        System.out.println("RegisterServlet destroyed!");
        // Cleanup if needed (e.g., close connections, release resources)
    }
}

