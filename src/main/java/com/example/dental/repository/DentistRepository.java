package com.example.dental.repository;

import com.example.dental.model.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DentistRepository extends JpaRepository<Dentist, Long> {
    Dentist findByEmail(String email);
    Dentist findByEmailAndPassword(String email, String password);
}
