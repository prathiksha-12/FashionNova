package com.fashionstore.dao;

import com.fashionstore.model.User;
import java.util.List;

public interface UserDao {

    // Insert new user (register)
    int addUser(User user);

    // Get user by email (login check)
    User getUserByEmail(String email);

    // Get user by id
    User getUserById(int id);

    // Get all users (admin use)
    List<User> getAllUsers();

    // Update user profile
    int updateUser(User user);

    // Delete user
    int deleteUser(int id);
}