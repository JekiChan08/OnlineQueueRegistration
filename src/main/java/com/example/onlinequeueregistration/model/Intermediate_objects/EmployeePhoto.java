package com.example.onlinequeueregistration.model.Intermediate_objects;

import com.example.onlinequeueregistration.model.FileEntity;
import com.example.onlinequeueregistration.model.Employee;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "employee_photos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeePhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "file_id", nullable = false)
    private FileEntity file;
}