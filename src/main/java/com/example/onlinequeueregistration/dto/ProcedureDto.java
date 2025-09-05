package com.example.onlinequeueregistration.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProcedureDto {
    private String name;
    private Integer durationMinutes;
    private BigDecimal price;
}