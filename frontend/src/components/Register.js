import React, { useState } from 'react';
import './Register.css';

/**
 * Register Component
 * 
 * This component handles user registration.
 * 
 * REACT CONCEPTS DEMONSTRATED:
 * 1. useState Hook: Manages form state (name, email, password, error, loading)
 * 2. Controlled Components: Form inputs are controlled by React state
 * 3. Event Handling: onChange, onSubmit events
 * 4. Props: Receives callbacks from parent component
 * 5. fetch() API: Making HTTP POST requests to backend
 * 
 * CONTROLLED FORMS:
 * - Form inputs are controlled by React state
 * - value={state} makes the input controlled
 * - onChange updates the state
 * - When state updates, component re-renders with new value
 */
function Register({ onSwitchToLogin, onRegisterSuccess }) {
  // useState Hook - create state variables
  // Each useState call returns: [currentValue, setterFunction]
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    password: ''
  });

  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);

  /**
   * Handle input change
   * 
   * This is called whenever user types in any form input.
   * We update the state with the new value.
   * 
   * Event Object:
   * - e.target.name: Name attribute of the input (name, email, password)
   * - e.target.value: Current value of the input
   */
  const handleChange = (e) => {
    // Update state with new value
    // We use the spread operator (...) to keep other fields unchanged
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });

    // Clear error when user starts typing
    if (error) {
      setError('');
    }
  };

  /**
   * Handle form submission
   * 
   * This is called when user clicks the Register button.
   * We prevent default form submission and make an API call instead.
   * 
   * fetch() API:
   * - Modern way to make HTTP requests in JavaScript
   * - Returns a Promise that resolves to a Response object
   * - First argument: URL
   * - Second argument: Options object (method, headers, body)
   */
  const handleSubmit = async (e) => {
    // Prevent default form submission (page reload)
    e.preventDefault();

    // Validate form data
    if (!formData.name.trim() || !formData.email.trim() || !formData.password.trim()) {
      setError('All fields are required');
      return;
    }

    // Set loading state (shows loading indicator)
    setLoading(true);
    setError('');

    try {
      // Make POST request to backend
      // fetch() returns a Promise
      // Using relative URL - Nginx will proxy to backend
      const response = await fetch('/api/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
        },
        // Convert form data to URL-encoded format
        // Format: name=value&name=value
        body: new URLSearchParams({
          name: formData.name,
          email: formData.email,
          password: formData.password
        })
      });

      // Parse JSON response
      const data = await response.json();

      // Check if request was successful
      if (response.ok && data.success) {
        // Registration successful
        setSuccess(true);
        setError('');

        // Clear form
        setFormData({
          name: '',
          email: '',
          password: ''
        });

        // Call parent callback after short delay
        setTimeout(() => {
          onRegisterSuccess();
        }, 1500);
      } else {
        // Registration failed - show error message
        setError(data.message || 'Registration failed. Please try again.');
      }
    } catch (err) {
      // Network error or other exception
      console.error('Registration error:', err);
      setError('Network error. Please check if backend is running.');
    } finally {
      // Always run - clears loading state
      setLoading(false);
    }
  };

  /**
   * Render the Register form
   * 
   * JSX (JavaScript XML):
   * - Syntax that looks like HTML but is actually JavaScript
   * - className instead of class (class is reserved in JavaScript)
   * - {} for JavaScript expressions
   */
  return (
    <div className="register-container">
      <div className="register-box">
        <h2>User Registration</h2>

        {/* Success Message - Conditional Rendering */}
        {success && (
          <div className="message success">
            Registration successful! Redirecting to login...
          </div>
        )}

        {/* Error Message - Conditional Rendering */}
        {error && (
          <div className="message error">
            {error}
          </div>
        )}

        {/* Registration Form */}
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="name">Name:</label>
            <input
              type="text"
              id="name"
              name="name"
              value={formData.name}
              onChange={handleChange}
              required
              placeholder="Enter your name"
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="email">Email:</label>
            <input
              type="email"
              id="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              required
              placeholder="Enter your email"
              disabled={loading}
            />
          </div>

          <div className="form-group">
            <label htmlFor="password">Password:</label>
            <input
              type="password"
              id="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              required
              placeholder="Enter your password"
              disabled={loading}
            />
          </div>

          <button type="submit" disabled={loading} className="submit-btn">
            {loading ? 'Registering...' : 'Register'}
          </button>
        </form>

        <div className="switch-link">
          Already have an account?{' '}
          <a href="#" onClick={(e) => {
            e.preventDefault();
            onSwitchToLogin();
          }}>
            Login
          </a>
        </div>
      </div>
    </div>
  );
}

export default Register;

