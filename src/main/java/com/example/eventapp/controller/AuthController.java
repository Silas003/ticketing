package com.example.eventapp.controller;

import com.example.eventapp.entity.User;
import com.example.eventapp.repository.UserRepository;
import com.example.eventapp.security.JwtUtil;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
    if (userRepository.existsByUsername(request.getUsername())) {
        return "Username already exists";
    }

    User user = User.builder()
            .username(request.getUsername())
            .password(passwordEncoder.encode(request.getPassword())) // MUST ENCODE
            .build();

    userRepository.save(user);
    return "User registered successfully";
}


    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        System.out.println("Login attempt: " + request.getUsername() + " " + request.getPassword());
    try {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        System.out.println("Authentication successful for: " + request.getUsername());
        return jwtUtil.generateToken(request.getUsername());
    } catch (AuthenticationException e) {
        System.out.println("Authentication failed for: " + request.getUsername() + " - " + e.getMessage());
        throw e; // Let Spring Security handle the 401
    }
}


    @Data
    static class AuthRequest {
        private String username;
        private String password;
    }
}
