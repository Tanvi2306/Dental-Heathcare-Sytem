package com.example.dental.service;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dental.model.Appointment;
import com.example.dental.repository.AppointmentRepository;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    /**
     * ✅ Calculate the average wait time (in minutes) for all completed appointments.
     */
    public double calculateAverageWaitTime() {
        List<Appointment> completedAppointments = appointmentRepository.findByStatus("Completed");

        if (completedAppointments.isEmpty()) {
            return 0.0;
        }

        double totalWaitMinutes = 0;
        int count = 0;

        for (Appointment appt : completedAppointments) {
            if (appt.getStartTime() != null && appt.getEndTime() != null) {
                long minutes = Duration.between(appt.getStartTime(), appt.getEndTime()).toMinutes();
                if (minutes > 0) {
                    totalWaitMinutes += minutes;
                    count++;
                }
            }
        }

        return count > 0 ? totalWaitMinutes / count : 0.0;
    }

    /**
     * ✅ Update appointment status (e.g., Confirmed / Completed / Cancelled)
     */
    @Transactional
    public Optional<Appointment> updateAppointmentStatus(Long id, String status) {
        Optional<Appointment> existingAppointment = appointmentRepository.findById(id);

        if (existingAppointment.isPresent()) {
            Appointment appointment = existingAppointment.get();
            appointment.setStatus(status);
            appointmentRepository.save(appointment);
            return Optional.of(appointment);
        }

        return Optional.empty();
    }
}
