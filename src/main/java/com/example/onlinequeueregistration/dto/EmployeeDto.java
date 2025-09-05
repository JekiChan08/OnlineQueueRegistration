package com.example.onlinequeueregistration.dto;

import com.example.onlinequeueregistration.model.enums.Role;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Data
public class EmployeeDto {
    private UUID id;
    private String fullName;
    private Role role;
    private MultipartFile image;
    private String phone;
}