package com.example.onlinequeueregistration.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Description {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(columnDefinition = "TEXT")
    private String text;

    @OneToMany
    @JoinColumn(name = "description_id")
    private List<Employee> doctors;

    @ElementCollection
    @CollectionTable(name = "description_procedure_prices", joinColumns = @JoinColumn(name = "description_id"))
    @MapKeyColumn(name = "procedure_name")
    @Column(name = "price")
    private Map<String, BigDecimal> procedurePrices;
}