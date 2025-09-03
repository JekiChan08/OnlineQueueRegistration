package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.MedicalService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalServiceRepository extends JpaRepository<MedicalService, Long> {
}