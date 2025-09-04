package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    List<Appointment> findByDate(LocalDate date); // Поиск записей по дате
}