package com.example.dental.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental.model.Appointment;
import com.example.dental.repository.AppointmentRepository;
import com.example.dental.repository.PatientRepository;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:8080") // 👈 match your frontend port
public class DashboardController {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public DashboardController(PatientRepository patientRepository,
                               AppointmentRepository appointmentRepository) {
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/summary")
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> summary = new HashMap<>();

        long totalPatients = patientRepository.count();
        LocalDate today = LocalDate.now();

        // Adjust formatter to your date format if stored as String
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        long todaysAppointments = appointmentRepository.findAll().stream()
                .filter(a -> toLocalDate(a, formatter) != null && toLocalDate(a, formatter).isEqual(today))
                .count();

        long completedToday = appointmentRepository.findAll().stream()
                .filter(a -> "Completed".equalsIgnoreCase(a.getStatus()))
                .filter(a -> toLocalDate(a, formatter) != null && toLocalDate(a, formatter).isEqual(today))
                .count();

        long followUps = appointmentRepository.findAll().stream()
                .filter(a -> "Follow-up".equalsIgnoreCase(a.getStatus()))
                .count();

        summary.put("totalPatients", totalPatients);
        summary.put("todaysAppointments", todaysAppointments);
        summary.put("completedToday", completedToday);
        summary.put("followUps", followUps);
        summary.put("avgWaitTime", 10);
        summary.put("satisfaction", 95);

        return summary;
    }

    // ✅ Helper method: safely convert date field to LocalDate
    private LocalDate toLocalDate(Appointment a, DateTimeFormatter formatter) {
        try {
            Object dateObj = a.getDate();
            if (dateObj instanceof LocalDate) {
                return (LocalDate) dateObj;
            } else if (dateObj instanceof String) {
                return LocalDate.parse((String) dateObj, formatter);
            }
        } catch (Exception e) {
            System.err.println("Invalid date for appointment: " + a.getDate());
        }
        return null;
    }
}
