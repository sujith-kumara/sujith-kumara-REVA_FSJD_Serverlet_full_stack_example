import React, { useState, useEffect } from 'react';
import './App.css';
import Register from './components/Register';
import Login from './components/Login';
import Home from './components/Home';

/**
 * App Component (Root Component)
 * 
 * This is the main component that manages application state and routing.
 * 
 * REACT CONCEPTS DEMONSTRATED:
 * 1. useState Hook: Manages component state (currentPage, user)
 * 2. useEffect Hook: Side effects (checking authentication on mount)
 * 3. Conditional Rendering: Showing different components based on state
 * 4. Props: Passing data and functions to child components
 * 5. Event Handling: Handling user interactions
 * 
 * COMPONENT STATE:
 * - currentPage: Tracks which page/component to display
 * - user: Stores authenticated user information
 */
function App() {
  // useState Hook - manages component state
  // useState returns an array: [currentValue, setterFunction]
  const [currentPage, setCurrentPage] = useState('login'); // 'login', 'register', 'home'
  const [user, setUser] = useState(null); // null when not logged in, user object when logged in

  /**
   * useEffect Hook
   * 
   * useEffect runs side effects in functional components.
   * It's called after the component renders.
   * 
   * useEffect(callback, dependencies)
   * - callback: Function to run
   * - dependencies: Array of values - effect runs when these change
   *   - [] (empty): Runs only once on mount
   *   - [value]: Runs when value changes
   *   - No array: Runs on every render (usually not desired)
   * 
   * This effect checks if user is already logged in when app loads.
   */
  useEffect(() => {
    // Check if user is already logged in (e.g., from previous session)
    // In a real app, you might check localStorage or make an API call
    checkAuthentication();
  }, []); // Empty array means this runs only once when component mounts

  /**
   * Check if user is authenticated by calling the home API
   * If successful, user is logged in; otherwise, they need to login
   */
  const checkAuthentication = async () => {
    try {
      // API call to check authentication status
      // GET request to backend /api/home endpoint
      // Using relative URL - Nginx will proxy to backend
      const response = await fetch('/api/home', {
        method: 'GET',
        credentials: 'include', // Include cookies in request
      });

      if (response.ok) {
        // User is authenticated
        const data = await response.json();
        if (data.success && data.user) {
          setUser(data.user);
          setCurrentPage('home');
        }
      }
    } catch (error) {
      // Error checking authentication - user is not logged in
      console.log('User not authenticated');
    }
  };

  /**
   * Handle successful login
   * Called by Login component after successful authentication
   */
  const handleLogin = (userData) => {
    setUser(userData);
    setCurrentPage('home');
  };

  /**
   * Handle logout
   * Called by Home component when user clicks logout
   */
  const handleLogout = async () => {
    try {
      // Call logout API
      // Using relative URL - Nginx will proxy to backend
      await fetch('/api/logout', {
        method: 'GET',
        credentials: 'include',
      });

      // Clear user state and redirect to login
      setUser(null);
      setCurrentPage('login');
    } catch (error) {
      console.error('Logout error:', error);
      // Even if API call fails, clear local state
      setUser(null);
      setCurrentPage('login');
    }
  };

  /**
   * Render component based on currentPage state
   * 
   * This demonstrates conditional rendering in React.
   * We show different components based on the currentPage value.
   */
  return (
    <div className="App">
      {/* Conditional Rendering: Show different components based on currentPage */}
      {currentPage === 'register' && (
        <Register
          onSwitchToLogin={() => setCurrentPage('login')}
          onRegisterSuccess={() => setCurrentPage('login')}
        />
      )}

      {currentPage === 'login' && !user && (
        <Login
          onSwitchToRegister={() => setCurrentPage('register')}
          onLoginSuccess={handleLogin}
        />
      )}

      {currentPage === 'home' && user && (
        <Home
          user={user}
          onLogout={handleLogout}
        />
      )}
    </div>
  );
}

export default App;

