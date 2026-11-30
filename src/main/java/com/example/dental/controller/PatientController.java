package com.example.dental.controller;

import com.example.dental.model.Patient;
import com.example.dental.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "http://localhost:8080")
public class PatientController {

    @Autowired
    private PatientRepository repo;

    @GetMapping("/all")
    public List<Patient> getAll() {
        return repo.findAll();
    }

    @PostMapping("/add")
    public Patient add(@RequestBody Patient p) {
        return repo.save(p);
    }
}
