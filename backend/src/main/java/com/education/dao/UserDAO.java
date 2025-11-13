package com.education.dao;

import com.education.db.DBConnection;
import com.education.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * UserDAO (Data Access Object)
 * 
 * This class handles all database operations related to users.
 * DAO pattern separates database logic from business logic.
 * 
 * KEY CONCEPTS:
 * 1. PreparedStatement: Pre-compiled SQL statements that prevent SQL injection
 * 2. ResultSet: Represents the results of a SQL query
 * 3. CRUD Operations: Create, Read, Update, Delete
 * 
 * SQL INJECTION PREVENTION:
 * Always use PreparedStatement with placeholders (?) instead of string concatenation!
 * Example: 
 *   BAD:  "SELECT * FROM users WHERE email = '" + email + "'"
 *   GOOD: "SELECT * FROM users WHERE email = ?" (then use setString)
 */
public class UserDAO {
    
    /**
     * Create a new user in the database
     * 
     * STEP-BY-STEP PROCESS:
     * 1. Get a database connection
     * 2. Prepare SQL statement with placeholders (?)
     * 3. Set parameter values
     * 4. Execute the statement
     * 5. Handle results
     * 6. Close resources
     * 
     * @param user User object containing name, email, and password
     * @return true if user was created successfully, false otherwise
     */
    public boolean createUser(User user) {
        // SQL INSERT statement
        // ? are placeholders that will be replaced with actual values
        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
        
        // try-with-resources automatically closes Connection and PreparedStatement
        // This ensures resources are always released, even if an exception occurs
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Set parameter values
            // Parameter indices start at 1 (not 0!)
            pstmt.setString(1, user.getName());      // Replace first ? with name
            pstmt.setString(2, user.getEmail());     // Replace second ? with email
            pstmt.setString(3, user.getPassword());  // Replace third ? with password
            
            // Execute the INSERT statement
            // executeUpdate() returns the number of rows affected
            int rowsAffected = pstmt.executeUpdate();
            
            // If rowsAffected > 0, the insert was successful
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error creating user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
        // Connection and PreparedStatement are automatically closed here
    }
    
    /**
     * Find a user by email
     * 
     * This is used for login - we check if the email exists in the database
     * 
     * @param email User's email address
     * @return User object if found, null otherwise
     */
    public User findByEmail(String email) {
        // SQL SELECT statement
        // We select all columns where email matches
        String sql = "SELECT id, name, email, password FROM users WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Set the email parameter
            pstmt.setString(1, email);
            
            // Execute the SELECT statement
            // executeQuery() returns a ResultSet containing the query results
            try (ResultSet rs = pstmt.executeQuery()) {
                
                // ResultSet.next() moves to the next row and returns false if no more rows
                if (rs.next()) {
                    // Create a User object from the ResultSet data
                    User user = new User();
                    user.setId(rs.getInt("id"));                    // Get id column
                    user.setName(rs.getString("name"));             // Get name column
                    user.setEmail(rs.getString("email"));           // Get email column
                    user.setPassword(rs.getString("password"));     // Get password column
                    
                    return user;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding user by email: " + e.getMessage());
            e.printStackTrace();
        }
        
        // User not found
        return null;
    }
    
    /**
     * Find a user by ID
     * 
     * Useful for retrieving user details after login (using session-stored ID)
     * 
     * @param id User's ID
     * @return User object if found, null otherwise
     */
    public User findById(int id) {
        String sql = "SELECT id, name, email, password FROM users WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Set the ID parameter (note: setInt for integer values)
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    
                    return user;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error finding user by ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Check if an email already exists in the database
     * 
     * Used during registration to prevent duplicate accounts
     * 
     * @param email Email to check
     * @return true if email exists, false otherwise
     */
    public boolean emailExists(String email) {
        // We use COUNT(*) to check if any rows match
        // This is more efficient than fetching all user data
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // COUNT(*) returns a number - if > 0, email exists
                    int count = rs.getInt(1);
                    return count > 0;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking if email exists: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Update user information
     * 
     * Example of UPDATE operation
     * 
     * @param user User object with updated information
     * @return true if update successful, false otherwise
     */
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, password = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPassword());
            pstmt.setInt(4, user.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete a user by ID
     * 
     * Example of DELETE operation
     * 
     * @param id User ID to delete
     * @return true if delete successful, false otherwise
     */
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

