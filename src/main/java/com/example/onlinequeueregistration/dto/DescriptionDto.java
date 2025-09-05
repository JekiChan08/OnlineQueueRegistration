package com.example.onlinequeueregistration.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class DescriptionDto {
    private String text;
    private List<EmployeeDto> doctors; // Врачи с фото (в DTO EmployeeDto включить photoUrl или подобное)
    private Map<String, BigDecimal> procedurePrices;
}