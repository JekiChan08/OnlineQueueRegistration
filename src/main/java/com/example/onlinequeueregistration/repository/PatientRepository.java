package com.example.onlinequeueregistration.repository;


import com.example.onlinequeueregistration.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Patient findByPhone(String phone); // Кастомный метод для поиска по телефону
}