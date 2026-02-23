// auth.js - Authentication utility

const AUTH = {
  token: localStorage.getItem('authToken'),
  
  login: function(email, password) {
    // For demo purposes, we'll just store the token
    localStorage.setItem('authToken', btoa(`${email}:${password}`));
    return true;
  },
  
  logout: function() {
    localStorage.removeItem('authToken');
    window.location.href = '/';
  },
  
  isAuthenticated: function() {
    return !!localStorage.getItem('authToken');
  },
  
  getToken: function() {
    return localStorage.getItem('authToken');
  },
  
  setToken: function(token) {
    localStorage.setItem('authToken', token);
  },
  
  getHeaders: function() {
    return {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${this.getToken()}`
    };
  }
};

// Initialize auth check
document.addEventListener('DOMContentLoaded', function() {
  if (!AUTH.isAuthenticated() && window.location.pathname !== '/login') {
    // Optionally redirect to login if not authenticated
    // window.location.href = '/login';
  }
});
