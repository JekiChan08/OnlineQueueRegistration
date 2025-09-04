package com.example.onlinequeueregistration.repository;


import com.example.onlinequeueregistration.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {
    Patient findByPhone(String phone); // Кастомный метод для поиска по телефону
}