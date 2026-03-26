package com.scholarship.scholarshipportal.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.scholarship.scholarshipportal.dto.RegisterRequestDTO;
import com.scholarship.scholarshipportal.entity.User;
import com.scholarship.scholarshipportal.exception.UserAlreadyExistsException;
import com.scholarship.scholarshipportal.repository.UserRepository;
import com.scholarship.scholarshipportal.config.JwtUtil;

/**
 * Enhanced Authentication Service with logging and email notifications
 */
@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;
    private final AuditService auditService;

    public AuthService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil,
            EmailService emailService,
            AuditService auditService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.emailService = emailService;
        this.auditService = auditService;
    }

    public String register(RegisterRequestDTO request) {
        logger.info("Registration attempt for username: {}", request.getUsername());

        if (userRepository.existsByUsername(request.getUsername())) {
            logger.warn("Registration failed: Username already exists - {}", request.getUsername());
            throw new UserAlreadyExistsException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            logger.warn("Registration failed: Email already exists - {}", request.getEmail());
            throw new UserAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Ensure role formatting (ROLE_ADMIN, ROLE_STUDENT)
        String roleStr = (request.getRole() != null) ? request.getRole().toUpperCase() : "STUDENT";
        if (!roleStr.startsWith("ROLE_")) {
            roleStr = "ROLE_" + roleStr;
        }
        user.setRole(roleStr);

        User savedUser = userRepository.save(user);

        // Log audit
        auditService.logAction("REGISTER", request.getUsername(), "USER", savedUser.getId(), 
                               "New user registered with role: " + roleStr);

        // Send welcome email (simulation)
        emailService.sendWelcomeEmail(request.getEmail(), request.getUsername());

        logger.info("User registered successfully: {} with role: {}", request.getUsername(), roleStr);
        return "User registered successfully";
    }

    public String login(String username, String password) {
        logger.info("Login attempt for username: {}", username);

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));

            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Log audit
            auditService.logAction("LOGIN", username, "USER", user.getId(), "User logged in successfully");

            logger.info("Login successful for user: {}", username);
            return jwtUtil.generateToken(username, user.getRole());

        } catch (Exception e) {
            logger.error("Login failed for username: {} - Error: {}", username, e.getMessage());
            throw e;
        }
    }
}