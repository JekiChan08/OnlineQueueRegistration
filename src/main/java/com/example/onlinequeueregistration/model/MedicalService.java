package com.example.onlinequeueregistration.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalService {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @OneToMany(mappedBy = "medicalService", cascade = CascadeType.ALL)
    private List<Procedure> procedures;

    @OneToMany
    @JoinColumn(name = "medical_service_id")
    private List<Employee> doctors;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "description_id")
    private Description description;

    @Column(columnDefinition = "TEXT")
    private String contraindications;
}