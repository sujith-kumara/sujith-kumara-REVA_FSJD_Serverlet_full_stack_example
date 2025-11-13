package com.education.model;

/**
 * User Model Class
 * 
 * This is a Plain Old Java Object (POJO) that represents a user in our system.
 * It contains all the fields from the 'users' table in the database.
 * 
 * Purpose:
 * - Holds user data
 * - Used to transfer data between layers (View -> Controller -> DAO -> Database)
 * - Follows JavaBean conventions (private fields, public getters/setters)
 */
public class User {
    
    // Private fields - encapsulation principle
    private int id;
    private String name;
    private String email;
    private String password;  // In production, this should be hashed!
    
    /**
     * Default constructor
     * Required for JavaBean pattern and JDBC operations
     */
    public User() {
    }
    
    /**
     * Constructor with parameters
     * Convenient way to create a User object with all fields
     */
    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    /**
     * Constructor without ID (used when creating new users)
     * The database will auto-generate the ID
     */
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
    // Getter and Setter methods
    // These allow controlled access to private fields (encapsulation)
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    /**
     * toString() method
     * Useful for debugging - returns a string representation of the object
     * NOTE: We exclude password for security reasons
     */
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

