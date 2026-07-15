package com.medical.patient.service;

import com.medical.patient.dto.PatientDTO;
import com.medical.patient.model.Patient;
import com.medical.patient.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;

    /**
     * Lấy tất cả bệnh nhân
     */
    public List<PatientDTO> getAllPatients() {
        logger.info("📋 Lấy tất cả bệnh nhân");
        List<Patient> patients = patientRepository.findAll();
        return patients.stream()
                .map(PatientDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Lấy bệnh nhân theo ID
     */
    public PatientDTO getPatientById(Long id) {
        logger.info("🔍 Lấy bệnh nhân với ID: {}", id);
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh nhân với ID: " + id));
        return PatientDTO.fromEntity(patient);
    }

    /**
     * Tạo mới bệnh nhân
     */
    public PatientDTO createPatient(PatientDTO patientDTO) {
        logger.info("📝 Tạo mới bệnh nhân: {}", patientDTO.getFullName());

        // Kiểm tra số điện thoại đã tồn tại
        if (patientRepository.existsByPhoneNumber(patientDTO.getPhoneNumber())) {
            throw new RuntimeException("Số điện thoại đã được đăng ký: " + patientDTO.getPhoneNumber());
        }

        // Convert DTO sang Entity và lưu
        Patient patient = patientDTO.toEntity();
        Patient savedPatient = patientRepository.save(patient);

        logger.info("✅ Đã tạo bệnh nhân với ID: {}", savedPatient.getId());
        return PatientDTO.fromEntity(savedPatient);
    }

    /**
     * Cập nhật bệnh nhân
     */
    public PatientDTO updatePatient(Long id, PatientDTO patientDTO) {
        logger.info("✏️ Cập nhật bệnh nhân với ID: {}", id);

        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh nhân với ID: " + id));

        // Cập nhật thông tin
        existingPatient.setFullName(patientDTO.getFullName());
        existingPatient.setDateOfBirth(patientDTO.getDateOfBirth());
        existingPatient.setGender(patientDTO.getGender());
        existingPatient.setPhoneNumber(patientDTO.getPhoneNumber());
        existingPatient.setAddress(patientDTO.getAddress());
        existingPatient.setMedicalHistory(patientDTO.getMedicalHistory());

        Patient updatedPatient = patientRepository.save(existingPatient);
        logger.info("✅ Đã cập nhật bệnh nhân với ID: {}", updatedPatient.getId());

        return PatientDTO.fromEntity(updatedPatient);
    }

    /**
     * Xóa bệnh nhân
     */
    public void deletePatient(Long id) {
        logger.info("🗑️ Xóa bệnh nhân với ID: {}", id);

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh nhân với ID: " + id));

        patientRepository.delete(patient);
        logger.info("✅ Đã xóa bệnh nhân với ID: {}", id);
    }

    /**
     * Tìm bệnh nhân theo số điện thoại
     */
    public PatientDTO getPatientByPhoneNumber(String phoneNumber) {
        logger.info("🔍 Tìm bệnh nhân theo số điện thoại: {}", phoneNumber);
        Patient patient = patientRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh nhân với số điện thoại: " + phoneNumber));
        return PatientDTO.fromEntity(patient);
    }

    /**
     * Tìm bệnh nhân theo tên
     */
    public List<PatientDTO> getPatientsByName(String fullName) {
        logger.info("🔍 Tìm bệnh nhân theo tên: {}", fullName);
        List<Patient> patients = patientRepository.findByFullNameContainingIgnoreCase(fullName);
        return patients.stream()
                .map(PatientDTO::fromEntity)
                .collect(Collectors.toList());
    }
}