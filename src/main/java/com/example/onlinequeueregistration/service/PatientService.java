package com.example.onlinequeueregistration.service;


import com.example.onlinequeueregistration.model.Patient;
import com.example.onlinequeueregistration.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

}
