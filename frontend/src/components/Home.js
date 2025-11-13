import React, { useState, useEffect } from 'react';
import './Home.css';

/**
 * Home Component
 * 
 * This is a protected component that displays user information.
 * Only accessible after successful login.
 * 
 * REACT CONCEPTS DEMONSTRATED:
 * 1. useState Hook: Manages component state
 * 2. useEffect Hook: Fetches user data on component mount
 * 3. Props: Receives user data and callbacks from parent
 * 4. Conditional Rendering: Shows different content based on state
 * 5. fetch() API: Making HTTP GET requests
 */
function Home({ user, onLogout }) {
  const [homeData, setHomeData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  /**
   * useEffect Hook
   * 
   * This effect runs when the component mounts.
   * It fetches the latest user data from the backend.
   * 
   * Dependencies: [] (empty array means run only once on mount)
   */
  useEffect(() => {
    fetchHomeData();
  }, []); // Empty dependency array means this runs once on mount

  /**
   * Fetch home page data from backend
   * 
   * This demonstrates making a GET request to a protected endpoint.
   * The backend will verify the session and return user data.
   */
  const fetchHomeData = async () => {
    setLoading(true);
    setError('');

    try {
      // GET request to protected endpoint
      // credentials: 'include' sends cookies (session ID)
      // Using relative URL - Nginx will proxy to backend
      const response = await fetch('/api/home', {
        method: 'GET',
        credentials: 'include', // Include cookies for session
      });

      const data = await response.json();

      if (response.ok && data.success) {
        // Successfully fetched home data
        setHomeData(data);
      } else {
        // Error fetching data
        setError(data.message || 'Failed to fetch home data');
      }
    } catch (err) {
      console.error('Error fetching home data:', err);
      setError('Network error. Please check if backend is running.');
    } finally {
      setLoading(false);
    }
  };

  /**
   * Handle logout
   * Calls the parent component's logout handler
   */
  const handleLogout = async () => {
    try {
      // Call logout API
      // Using relative URL - Nginx will proxy to backend
      await fetch('/api/logout', {
        method: 'GET',
        credentials: 'include',
      });

      // Call parent callback to update app state
      onLogout();
    } catch (err) {
      console.error('Logout error:', err);
      // Even if API call fails, call parent callback
      onLogout();
    }
  };

  return (
    <div className="home-container">
      <div className="home-box">
        <h1>Welcome Home!</h1>

        {/* Loading State - Conditional Rendering */}
        {loading && (
          <div className="loading">
            Loading...
          </div>
        )}

        {/* Error State - Conditional Rendering */}
        {error && (
          <div className="message error">
            {error}
          </div>
        )}

        {/* User Information - Conditional Rendering */}
        {homeData && homeData.user && (
          <div className="user-info">
            <h2>User Information</h2>
            <div className="info-item">
              <strong>ID:</strong> {homeData.user.id}
            </div>
            <div className="info-item">
              <strong>Name:</strong> {homeData.user.name}
            </div>
            <div className="info-item">
              <strong>Email:</strong> {homeData.user.email}
            </div>
            
            {homeData.sessionId && (
              <div className="info-item">
                <strong>Session ID:</strong> {homeData.sessionId.substring(0, 20)}...
              </div>
            )}

            {homeData.cookieEmail && homeData.cookieEmail !== 'none' && (
              <div className="info-item">
                <strong>Cookie Email:</strong> {homeData.cookieEmail}
              </div>
            )}
          </div>
        )}

        {/* Fallback: Use props if API data not available */}
        {!homeData && !loading && !error && user && (
          <div className="user-info">
            <h2>User Information</h2>
            <div className="info-item">
              <strong>ID:</strong> {user.id}
            </div>
            <div className="info-item">
              <strong>Name:</strong> {user.name}
            </div>
            <div className="info-item">
              <strong>Email:</strong> {user.email}
            </div>
          </div>
        )}

        {/* Educational Information */}
        <div className="info-box">
          <h3>What's happening here?</h3>
          <ul>
            <li><strong>Props:</strong> User data is passed from parent component via props</li>
            <li><strong>useEffect:</strong> Component fetches fresh data from backend on mount</li>
            <li><strong>Session:</strong> Backend verifies your session before returning data</li>
            <li><strong>Cookies:</strong> Session ID is sent automatically via cookies</li>
          </ul>
        </div>

        {/* Logout Button */}
        <button onClick={handleLogout} className="logout-btn">
          Logout
        </button>
      </div>
    </div>
  );
}

export default Home;

