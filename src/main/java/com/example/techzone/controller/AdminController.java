package com.example.techzone.controller;

import com.example.techzone.model.Admin;
import com.example.techzone.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admins")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AdminController(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ----------------- Admin Login -----------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        Optional<Admin> adminOptional = adminRepository.findByEmail(credentials.get("email"));

        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            if (passwordEncoder.matches(credentials.get("password"), admin.getPassword())) {
                // Response contains admin id and email for frontend
                Map<String, Object> response = Map.of(
                        "id", admin.getId(),
                        "email", admin.getEmail()
                );
                return ResponseEntity.ok(response);
            }
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Invalid credentials"));
    }

    // ----------------- Create Admin (optional) -----------------
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Admin admin) {
        // Encode password before saving
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        Admin savedAdmin = adminRepository.save(admin);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", savedAdmin.getId(),
                "email", savedAdmin.getEmail()
        ));
    }
}
