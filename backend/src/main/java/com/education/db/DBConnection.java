package com.education.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection Class
 * 
 * This class manages database connections using JDBC (Java Database Connectivity).
 * JDBC is a Java API that allows Java programs to execute SQL statements.
 * 
 * KEY CONCEPTS:
 * 1. JDBC Driver: A library that implements the JDBC API for a specific database (MySQL)
 * 2. Connection URL: A string that specifies the database location and connection parameters
 * 3. Connection Pooling: (Not implemented here, but used in production for performance)
 * 
 * DATABASE CONNECTION STEPS:
 * 1. Load the JDBC driver
 * 2. Get a connection using DriverManager
 * 3. Use the connection to execute SQL statements
 * 4. Close the connection when done (important for resource management!)
 */
public class DBConnection {
    
    // Database connection parameters
    // These are typically loaded from environment variables or config files in production
    
    // Database host - using Docker service name 'mysql-db'
    // In Docker Compose, services can communicate using their service names
    private static final String DB_HOST = System.getenv().getOrDefault("DB_HOST", "localhost");
    
    // Database port - MySQL default is 3306
    private static final String DB_PORT = System.getenv().getOrDefault("DB_PORT", "3306");
    
    // Database name
    private static final String DB_NAME = System.getenv().getOrDefault("DB_NAME", "demo");
    
    // Database credentials
    private static final String DB_USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String DB_PASS = System.getenv().getOrDefault("DB_PASS", "root");
    
    // JDBC Connection URL format: jdbc:mysql://host:port/database?parameters
    // ?useSSL=false: Disables SSL for local development
    // &allowPublicKeyRetrieval=true: Allows client to automatically request the public key from the server
    private static final String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME 
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    
    // MySQL JDBC Driver class name
    // com.mysql.cj.jdbc.Driver is the driver for MySQL Connector/J 8.0+
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
    
    /**
     * Static initialization block
     * This runs once when the class is first loaded into memory
     * 
     * STEP 1: Load the JDBC Driver
     * The driver registers itself with DriverManager so it can be used to create connections
     */
    static {
        try {
            // Load the MySQL JDBC driver
            // In newer JDBC versions (4.0+), this step is often optional due to auto-loading,
            // but it's good practice to be explicit
            Class.forName(DRIVER_CLASS);
            System.out.println("MySQL JDBC Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: MySQL JDBC Driver not found!");
            System.err.println("Make sure mysql-connector-j is in your classpath.");
            e.printStackTrace();
            throw new RuntimeException("Cannot load JDBC driver", e);
        }
    }
    
    /**
     * Get a database connection
     * 
     * STEP 2: Create a connection using DriverManager
     * 
     * @return Connection object representing a connection to the database
     * @throws SQLException if connection fails
     * 
     * IMPORTANT NOTES:
     * - Always close connections when done (use try-with-resources)
     * - Connection is a limited resource - don't keep them open unnecessarily
     * - In production, use connection pooling (e.g., HikariCP) for better performance
     */
    public static Connection getConnection() throws SQLException {
        try {
            // DriverManager.getConnection() creates a new connection to the database
            // It uses the loaded driver to establish the connection
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            
            // Set auto-commit to true (default)
            // Auto-commit means each SQL statement is automatically committed
            // For transactions, you would set this to false and manually commit/rollback
            conn.setAutoCommit(true);
            
            System.out.println("Database connection established successfully!");
            return conn;
            
        } catch (SQLException e) {
            System.err.println("ERROR: Failed to connect to database!");
            System.err.println("URL: " + DB_URL);
            System.err.println("Make sure MySQL is running and the database exists.");
            throw e;
        }
    }
    
    /**
     * Test the database connection
     * Useful for debugging and verifying database connectivity
     */
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            // try-with-resources automatically closes the connection
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Database connection test successful!");
                System.out.println("  Database: " + conn.getCatalog());
                System.out.println("  URL: " + conn.getMetaData().getURL());
            }
        } catch (SQLException e) {
            System.err.println("✗ Database connection test failed!");
            e.printStackTrace();
        }
    }
    
    /**
     * Close a database connection safely
     * 
     * NOTE: With try-with-resources, this is usually automatic,
     * but it's included here for demonstration purposes
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing database connection:");
                e.printStackTrace();
            }
        }
    }
}

