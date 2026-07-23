package com.intellilearn.service;

import com.intellilearn.dto.LoginRequest;
import com.intellilearn.dto.LoginResponse;
import com.intellilearn.dto.RegisterRequest;
import com.intellilearn.dto.RegisterResponse;
import com.intellilearn.entity.User;


import java.util.List;
import java.util.Optional;

public interface UserService {

    User saveUser(User user);

    Optional<User> getUserById(Long id);

    Optional<User> getUserByEmail(String email);

    List<User> getAllUsers();

    void deleteUser(Long id);
    
    RegisterResponse registerUser(RegisterRequest request);

    LoginResponse loginUser(LoginRequest request);

}