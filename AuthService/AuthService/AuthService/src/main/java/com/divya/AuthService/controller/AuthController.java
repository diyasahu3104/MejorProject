package com.divya.AuthService.controller;

import com.divya.AuthService.dto.AuthResponse;
import com.divya.AuthService.dto.LoginRequest;
import com.divya.AuthService.dto.RegisterRequest;
import com.divya.AuthService.entity.User;
import com.divya.AuthService.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register/student")
    public ResponseEntity<String> registerStudent(@RequestBody RegisterRequest request) {
        service.registerStudent(request);
        return ResponseEntity.ok("Student Registered");
    }

    @PostMapping("/register/mentor")
    public ResponseEntity<String> registerMentor(@RequestBody RegisterRequest request) {
        service.registerMentor(request);
        return ResponseEntity.ok("Mentor Registered - Complete Profile");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(service.login(request));
    }
    @GetMapping("/mentor")
    public List<User> findApprovedMentors() {
        return service.findByRoleAndStatus("ROLE_MENTOR", "APPROVED");
    }
    @GetMapping("/students")
    public List<User> findStudents() {
        return service.findByRole("ROLE_STUDENT");
    }




}
