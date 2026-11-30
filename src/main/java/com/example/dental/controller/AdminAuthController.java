package com.example.dental.controller;

import com.example.dental.model.Admin;
import com.example.dental.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:8080") // your frontend port
public class AdminAuthController {

    @Autowired
    private AdminRepository adminRepo;

    // ✅ Register new admin
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Admin admin) {
        if (adminRepo.findByEmail(admin.getEmail()) != null) {
            return ResponseEntity.badRequest().body("Email already exists");
        }
        adminRepo.save(admin);
        return ResponseEntity.ok(admin);
    }

    // ✅ Login existing admin
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String password = req.get("password");

        Admin admin = adminRepo.findByEmailAndPassword(email, password);
        if (admin == null) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        return ResponseEntity.ok(admin);
    }
}
