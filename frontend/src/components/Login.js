import React, { useState } from 'react';
import './Login.css';

/**
 * Login Component
 * 
 * This component handles user authentication.
 * 
 * REACT CONCEPTS DEMONSTRATED:
 * 1. useState Hook: Manages form state
 * 2. Controlled Components: Form inputs controlled by state
 * 3. Event Handling: onChange, onSubmit
 * 4. Props: Receives callbacks from parent
 * 5. fetch() API: Making HTTP POST requests
 * 6. Async/Await: Handling asynchronous operations
 */
function Login({ onSwitchToRegister, onLoginSuccess }) {
  // State for form data
  const [formData, setFormData] = useState({
    email: '',
    password: ''
  });

  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  /**
   * Handle input change
   * Updates state when user types in form fields
   */
  const handleChange = (e) => {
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
   * Makes a POST request to the backend login endpoint.
   * On success, calls the parent callback with user data.
   */
  const handleSubmit = async (e) => {
    e.preventDefault();

    // Validate form
    if (!formData.email.trim() || !formData.password.trim()) {
      setError('Email and password are required');
      return;
    }

    setLoading(true);
    setError('');

    try {
      // Make POST request to backend
      // credentials: 'include' sends cookies (for session management)
      // Using relative URL - Nginx will proxy to backend
      const response = await fetch('/api/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
        },
        credentials: 'include', // Include cookies in request
        body: new URLSearchParams({
          email: formData.email,
          password: formData.password
        })
      });

      // Parse JSON response
      const data = await response.json();

      // Check if login was successful
      if (response.ok && data.success) {
        // Login successful - clear error and form
        setError('');
        setFormData({
          email: '',
          password: ''
        });

        // Call parent callback with user data
        // This will update the parent component's state
        onLoginSuccess(data.user);
      } else {
        // Login failed - show error message
        setError(data.message || 'Login failed. Please check your credentials.');
      }
    } catch (err) {
      // Network error
      console.error('Login error:', err);
      setError('Network error. Please check if backend is running.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="login-container">
      <div className="login-box">
        <h2>User Login</h2>

        {/* Error Message - Conditional Rendering */}
        {error && (
          <div className="message error">
            {error}
          </div>
        )}

        {/* Login Form */}
        <form onSubmit={handleSubmit}>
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
              autoComplete="email"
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
              autoComplete="current-password"
            />
          </div>

          <button type="submit" disabled={loading} className="submit-btn">
            {loading ? 'Logging in...' : 'Login'}
          </button>
        </form>

        <div className="switch-link">
          Don't have an account?{' '}
          <a href="#" onClick={(e) => {
            e.preventDefault();
            onSwitchToRegister();
          }}>
            Register
          </a>
        </div>
      </div>
    </div>
  );
}

export default Login;

