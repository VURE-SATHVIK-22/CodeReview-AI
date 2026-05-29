import React, { createContext, useState, useEffect } from 'react';
import api from '../api/axiosConfig';

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);

  useEffect(() => {
    const token = localStorage.getItem('token');
    const username = localStorage.getItem('username');
    if (token && username) {
      setUser({ token, username });
    }
  }, []);

  const login = async (username, password) => {
    const res = await api.post('/auth/login', { username, password });
    const { token, username: u } = res.data;
    localStorage.setItem('token', token);
    localStorage.setItem('username', u);
    setUser({ token, username: u });
  };

  const register = async (username, password) => {
    const res = await api.post('/auth/register', { username, password });
    const { token, username: u } = res.data;
    localStorage.setItem('token', token);
    localStorage.setItem('username', u);
    setUser({ token, username: u });
  };

  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
};
