package com.intellilearn.service.impl;

import com.intellilearn.entity.User;
import com.intellilearn.repository.UserRepository;
import com.intellilearn.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.intellilearn.dto.RegisterRequest;
import com.intellilearn.dto.RegisterResponse;
import com.intellilearn.entity.AccountStatus;
import com.intellilearn.entity.Role;
import com.intellilearn.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.intellilearn.dto.LoginRequest;
import com.intellilearn.dto.LoginResponse;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
public RegisterResponse registerUser(RegisterRequest request) {

    // Check if email already exists
    if (userRepository.existsByEmail(request.getEmail())) {
        return new RegisterResponse("Email already exists.", false);
    }

    // Check if passwords match
    if (!request.getPassword().equals(request.getConfirmPassword())) {
        return new RegisterResponse("Passwords do not match.", false);
    }

    // Find role
    Role role = roleRepository.findByRoleName(request.getRole())
            .orElseThrow(() -> new RuntimeException("Role not found"));

    // Create new user
    User user = new User();

    user.setEmail(request.getEmail());
    user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
    user.setRole(role);
    user.setIsVerified(false);
    user.setAccountStatus(AccountStatus.ACTIVE);

    userRepository.save(user);

    return new RegisterResponse("Registration Successful", true);
    }

    @Override
public LoginResponse loginUser(LoginRequest request) {

    // Find user by email
    Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());

    if (optionalUser.isEmpty()) {
        return new LoginResponse("Invalid Email", false);
    }

    User user = optionalUser.get();

    // Check password
    if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
        return new LoginResponse("Invalid Password", false);
    }

    return new LoginResponse("Login Successful", true);
}

}