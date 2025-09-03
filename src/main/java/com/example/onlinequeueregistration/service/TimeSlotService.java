package com.example.onlinequeueregistration.service;

import com.example.onlinequeueregistration.model.TimeSlot;
import com.example.onlinequeueregistration.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TimeSlotService {
    private final TimeSlotRepository timeSlotRepository;

    public List<TimeSlot> getAvailableSlots(LocalDate date) {
        return timeSlotRepository.findByDateAndAvailable(date, true);
    }

}