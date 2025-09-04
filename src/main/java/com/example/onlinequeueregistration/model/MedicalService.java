package com.example.onlinequeueregistration.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalService { //Медицинская услуга
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private Integer durationMinutes;

    private BigDecimal price;

    @ManyToMany(mappedBy = "services")
    private List<Appointment> appointments;
}
