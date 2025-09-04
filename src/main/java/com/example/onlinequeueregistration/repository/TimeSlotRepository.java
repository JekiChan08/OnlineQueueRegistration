package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, UUID> {
    List<TimeSlot> findByDateAndAvailable(LocalDate date, Boolean available); // Доступные слоты по дате
}