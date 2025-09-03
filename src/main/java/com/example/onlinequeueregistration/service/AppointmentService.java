package com.example.onlinequeueregistration.service;


import com.example.onlinequeueregistration.repository.AppointmentRepository;
import com.example.onlinequeueregistration.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final MedicalServiceService medicalServiceService;

}