package com.SpringFrame.EventBookingSystem.Service;

import com.SpringFrame.EventBookingSystem.model.User;

public interface UserService {

    User saveUser(User user);

    User getUserById(Long id);

    User findByEmail(String email);

    User registerUser(User user);
}