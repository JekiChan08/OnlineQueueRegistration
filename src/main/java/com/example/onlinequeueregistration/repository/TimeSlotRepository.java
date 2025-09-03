package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {
    List<TimeSlot> findByDateAndAvailable(LocalDate date, Boolean available); // Доступные слоты по дате
}