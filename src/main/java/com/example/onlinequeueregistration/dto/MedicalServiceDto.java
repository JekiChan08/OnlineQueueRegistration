package com.example.onlinequeueregistration.dto;

import lombok.Data;

import java.util.List;

@Data
public class MedicalServiceDto {
    private String name;
    private List<ProcedureDto> procedures;
}