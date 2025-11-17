package org.example.Learning.controller;

import jakarta.validation.Valid;
import org.example.Learning.dto.ForgotPasswordDto;
import org.example.Learning.dto.LoginRequestDto;
import org.example.Learning.dto.RegisterRequestDto;
import org.example.Learning.model.EmployeeEntity;
import org.example.Learning.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<EmployeeEntity> register(@Valid @RequestBody RegisterRequestDto request) {
        EmployeeEntity registeredEmployee = authService.register(request);
        return new ResponseEntity<>(registeredEmployee, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDto request) {
        String response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Void> forgotPassword(@Valid @RequestBody ForgotPasswordDto request) {
        authService.forgotPassword(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        authService.logout();
        return ResponseEntity.ok().build();
    }
}
