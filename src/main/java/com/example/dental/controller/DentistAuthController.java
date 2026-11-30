package com.example.dental.controller;

import com.example.dental.model.Dentist;
import com.example.dental.repository.DentistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dentists")
@CrossOrigin(origins = {"http://localhost:8080"}) // ✅ Allow frontend dev ports
public class DentistAuthController {

    @Autowired
    private DentistRepository dentistRepo;

    // ✅ Register new dentist
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Dentist dentist) {
        try {
            if (dentistRepo.findByEmail(dentist.getEmail()) != null) {
                return ResponseEntity.badRequest().body("Email already exists");
            }

            Dentist savedDentist = dentistRepo.save(dentist);
            return ResponseEntity.ok(savedDentist);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error registering dentist: " + e.getMessage());
        }
    }

    // ✅ Dentist login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String password = req.get("password");

        Dentist dentist = dentistRepo.findByEmailAndPassword(email, password);
        if (dentist == null) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
        return ResponseEntity.ok(dentist);
    }

    // ✅ Get all dentists (optional for admin)
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(dentistRepo.findAll());
    }
}
