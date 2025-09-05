package com.example.onlinequeueregistration.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class MedicalServiceResponseDto {
    private UUID id;
    private String name;
    private List<ProcedureDto> procedures;
    private EmployeeDto doctor; // Если нужно реализовать с несколькоми
    private DescriptionDto description;
    private String contraindications;
}