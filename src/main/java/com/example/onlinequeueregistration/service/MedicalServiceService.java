package com.example.onlinequeueregistration.service;

import com.example.onlinequeueregistration.model.MedicalService;
import com.example.onlinequeueregistration.repository.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalServiceService {
    private final MedicalServiceRepository serviceRepository;

    public List<MedicalService> getAllServices() {
        return serviceRepository.findAll();
    }

    public MedicalService getById(Long id) {
        return serviceRepository.findById(id).orElseThrow(() -> new RuntimeException("Услуга не найдена"));
    }
}