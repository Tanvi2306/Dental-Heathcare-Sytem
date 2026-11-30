package com.example.dental.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.dental.model.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // ✅ Fetch all appointments on a specific date
    List<Appointment> findByDate(LocalDate date);

    // ✅ Fetch appointments for a given date range
    List<Appointment> findByDateBetween(LocalDate start, LocalDate end);

    // ✅ Count appointments by specific date (for dashboard)
    long countByDate(LocalDate date);

    // ✅ Count appointments by date and status (e.g., "Completed")
    long countByDateAndStatus(LocalDate date, String status);

    // ✅ Count all appointments by a given status (e.g., "Follow-up")
    long countByStatus(String status);

    // ✅ Fetch all appointments by status (used in wait time calculation)
    List<Appointment> findByStatus(String status);

    // ✅ Custom JPQL to update appointment status directly
    @Modifying
    @Transactional
    @Query("UPDATE Appointment a SET a.status = :status WHERE a.id = :id")
    int updateStatusById(Long id, String status);
}
