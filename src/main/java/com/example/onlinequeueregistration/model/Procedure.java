package com.example.onlinequeueregistration.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Procedure {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private Integer durationMinutes;

    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "medical_service_id") // Здесь если что продумаем по лучше
    @JsonBackReference
    private MedicalService medicalService;
}