package org.example.Learning.service;

import org.example.Learning.dto.ForgotPasswordDto;
import org.example.Learning.dto.LoginRequestDto;
import org.example.Learning.dto.RegisterRequestDto;
import org.example.Learning.model.EmployeeEntity;
import org.example.Learning.repository.EmployeeRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public EmployeeEntity register(RegisterRequestDto request) {
        if (employeeRepository.findByEmailAddress(request.getEmailAddress()).isPresent()) {
            throw new RuntimeException("Email address already registered");
        }

        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(UUID.randomUUID()); // Assuming UUID for ID
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setEmailAddress(request.getEmailAddress());
        employee.setContactNumber(request.getContactNumber());
        employee.setPassword(passwordEncoder.encode(request.getPassword()));
        employee.setCreatedAt(LocalDateTime.now());
        employee.setUpdatedAt(LocalDateTime.now());
        // Set default role or other initial values if needed
        employee.setRoleId(UUID.fromString("a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11")); // Example default role ID

        return employeeRepository.save(employee);
    }

    public String login(LoginRequestDto request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmailAddress(), request.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        // In a real application, you would generate and return a JWT token here
        return "User logged in successfully. (JWT token would be here)";
    }

    public void forgotPassword(ForgotPasswordDto request) {
        // In a real application, this would involve:
        // 1. Finding the user by email
        // 2. Generating a password reset token
        // 3. Storing the token with an expiry date
        // 4. Sending an email to the user with a reset link containing the token
        System.out.println("Forgot password request for: " + request.getEmailAddress());
        // For now, just a placeholder
    }

    public void logout() {
        SecurityContextHolder.clearContext();
        // In a real application, if using JWTs, you might invalidate the token on the client side
        System.out.println("User logged out.");
    }
}
