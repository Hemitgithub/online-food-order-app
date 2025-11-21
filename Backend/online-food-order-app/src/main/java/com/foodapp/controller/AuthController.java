package com.foodapp.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.foodapp.model.User;
import com.foodapp.repository.UserRepo;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    // DTO class only for login request
    public static class LoginRequest {
        public String email;
        public String password;
    }

    // REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        // check if email already exists
        Optional<User> existing = userRepo.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return "User already exists with this email";
        }
        userRepo.save(user);   // saves to users table
        return "Registration successful";
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        Optional<User> existing = userRepo.findByEmail(request.email);
        if (existing.isPresent()) {
            User user = existing.get();
            if (user.getPassword().equals(request.password)) {
                // in real world return JWT token etc.
                return "Login successful:" + user.getName();
            }
        }
        return "Invalid email or password";
    }
}
