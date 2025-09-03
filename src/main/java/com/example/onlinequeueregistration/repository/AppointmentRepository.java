package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDate(LocalDate date); // Поиск записей по дате
}