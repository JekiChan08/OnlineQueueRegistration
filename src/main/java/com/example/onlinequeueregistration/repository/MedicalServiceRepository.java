package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.MedicalService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MedicalServiceRepository extends JpaRepository<MedicalService, UUID> {

    Optional<MedicalService> findByName(String name);
}