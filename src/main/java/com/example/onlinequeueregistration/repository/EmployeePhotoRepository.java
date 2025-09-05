package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.Intermediate_objects.EmployeePhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeePhotoRepository extends JpaRepository<EmployeePhoto, UUID> {
}
