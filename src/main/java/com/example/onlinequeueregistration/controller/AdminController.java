package com.example.onlinequeueregistration.controller;


import com.example.onlinequeueregistration.dto.MedicalServiceDto;
import com.example.onlinequeueregistration.model.MedicalService;
import com.example.onlinequeueregistration.model.Procedure;
import com.example.onlinequeueregistration.service.MedicalServiceService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/medical-service")
@AllArgsConstructor
public class AdminController {
    private MedicalServiceService medicalServiceService;

    @PostMapping("/create")
    public ResponseEntity<?> createMedicalService(@RequestBody MedicalServiceDto dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        if (dto.getProcedures() == null || dto.getProcedures().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        Optional<MedicalService> existingService = medicalServiceService.findByName(dto.getName());
        if (existingService.isPresent()) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Услуга с таким названием уже существует: " + dto.getName());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        MedicalService medicalService = new MedicalService();
        medicalService.setName(dto.getName());

        List<Procedure> procedures = dto.getProcedures().stream().map(proc -> {
            Procedure procedure = new Procedure();
            procedure.setName(proc.getName());
            procedure.setDurationMinutes(proc.getDurationMinutes());
            procedure.setPrice(proc.getPrice());
            procedure.setMedicalService(medicalService);
            return procedure;
        }).toList();
        medicalService.setProcedures(procedures);

        return ResponseEntity.ok(medicalServiceService.save(medicalService));
    }
}
