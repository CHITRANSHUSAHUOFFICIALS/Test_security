package com.code.security.Test_Security.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        // Initialize the service before each test
        jwtService = new JwtService();
    }

    @Test
    void testGenerateToken() {
        // Arrange
        String username = "testuser";

        // Act
        String token = jwtService.generateToken(username);

        // Assert
        assertNotNull(token, "Generated token should not be null");
        assertFalse(token.isEmpty(), "Generated token should not be empty");
        
        // A standard JWT has three parts separated by dots: header.payload.signature
        assertEquals(3, token.split("\\.").length, "JWT should consist of 3 parts");
    }

    @Test
    void testExtractUserName() {
        // Arrange
        String username = "testuser";
        String token = jwtService.generateToken(username);

        // Act
        String extractedUsername = jwtService.extractUserName(token);

        // Assert
        assertEquals(username, extractedUsername, "Extracted username should match the token's subject");
    }

    @Test
    void testValidateToken_ValidToken() {
        // Arrange
        String username = "testuser";
        String token = jwtService.generateToken(username);
        
        // Create a dummy UserDetails object with the same username
        UserDetails userDetails = new User(username, "password123", Collections.emptyList());

        // Act
        boolean isValid = jwtService.validateToken(token, userDetails);

        // Assert
        assertTrue(isValid, "Token should be valid for the matching user");
    }

    @Test
    void testValidateToken_InvalidUsername() {
        // Arrange
        String token = jwtService.generateToken("mockuser");
        
        // Create user details with a DIFFERENT username
        UserDetails userDetails = new User("differentuser", "password123", Collections.emptyList());

        // Act
        boolean isValid = jwtService.validateToken(token, userDetails);

        // Assert
        assertFalse(isValid, "Token should be invalid when usernames do not match");
    }
}
