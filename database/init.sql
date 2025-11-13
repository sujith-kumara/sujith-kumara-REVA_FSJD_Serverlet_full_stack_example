-- SQL Initialization Script for MySQL Database
-- This script runs automatically when MySQL container starts for the first time
-- It creates the database schema and inserts initial data

-- Use the demo database
USE demo;

-- Create users table
-- This table stores user registration and authentication data
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Primary key - auto-incrementing ID',
    name VARCHAR(100) NOT NULL COMMENT 'User full name',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'User email address (must be unique)',
    password VARCHAR(255) NOT NULL COMMENT 'User password (in production, this should be hashed!)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Account creation timestamp',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Last update timestamp'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='User accounts table';

-- Insert default admin user
-- Password is 'admin123' (in production, this should be hashed!)
-- This user can be used for testing purposes
INSERT INTO users (name, email, password) 
VALUES ('Admin User', 'admin@example.com', 'admin123')
ON DUPLICATE KEY UPDATE name=name; -- Prevent duplicate entry error

-- Insert a test user
INSERT INTO users (name, email, password) 
VALUES ('Test User', 'test@example.com', 'test123')
ON DUPLICATE KEY UPDATE name=name;

-- Display created tables
SHOW TABLES;

-- Display users table structure
DESCRIBE users;

-- Display initial users
SELECT id, name, email, created_at FROM users;

