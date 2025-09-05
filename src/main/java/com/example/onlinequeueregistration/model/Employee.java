package com.example.onlinequeueregistration.model;

import com.example.onlinequeueregistration.model.Intermediate_objects.EmployeePhoto;
import com.example.onlinequeueregistration.model.enums.Role;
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
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String fullName;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String phone;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmployeePhoto> photos; // Список фото (для масштабируемости, но обычно одно, пока что)
}