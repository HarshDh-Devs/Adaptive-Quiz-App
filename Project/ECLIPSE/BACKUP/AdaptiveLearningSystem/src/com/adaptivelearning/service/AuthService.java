package com.adaptivelearning.service;

import com.adaptivelearning.dao.UserDAO;
import com.adaptivelearning.model.User;

public class AuthService {
    private UserDAO userDao;
    
    public AuthService() {
        this.userDao = new UserDAO();
    }
    
    public boolean register(User user) {
        return userDao.registerUser(user);
    }
    
    public User login(String username, String password) {
        return userDao.loginUser(username, password);
    }
}