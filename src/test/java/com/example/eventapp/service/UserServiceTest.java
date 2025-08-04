package com.example.eventapp.service;

import com.example.eventapp.entity.User;
import com.example.eventapp.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void testUserRegistration() {
        User user = User.builder()
                .username("testuser")
                .password(passwordEncoder.encode("pass"))
                .build();

        userRepository.save(user);

        assertTrue(userRepository.existsByUsername("testuser"));
    }
}
