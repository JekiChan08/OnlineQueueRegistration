package com.example.onlinequeueregistration.service;

import com.example.onlinequeueregistration.dto.*;
import com.example.onlinequeueregistration.model.*;
import com.example.onlinequeueregistration.model.Intermediate_objects.EmployeePhoto;
import com.example.onlinequeueregistration.model.enums.Role;
import com.example.onlinequeueregistration.repository.EmployeePhotoRepository;
import com.example.onlinequeueregistration.repository.EmployeeRepository;
import com.example.onlinequeueregistration.repository.MedicalServiceRepository;
import com.example.onlinequeueregistration.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MedicalServiceService {

    private final FileUploadService fileUploadService;
    private final EmployeeRepository employeeRepository;
    private final EmployeePhotoRepository employeePhotoRepository;
    private final MedicalServiceRepository medicalServiceRepository;

    @Value("${file.upload.dir}")
    private String fileUploadDir;





    public MedicalService save(MedicalService medicalService) {
        return medicalServiceRepository.save(medicalService);
    }
}