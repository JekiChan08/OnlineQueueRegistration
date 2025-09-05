package com.example.onlinequeueregistration.repository;

import com.example.onlinequeueregistration.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
}
