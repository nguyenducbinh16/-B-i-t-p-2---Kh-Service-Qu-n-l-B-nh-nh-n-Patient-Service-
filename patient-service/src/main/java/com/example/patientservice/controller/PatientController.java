package com.medical.patient.controller;

import com.medical.patient.dto.PatientDTO;
import com.medical.patient.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);

    @Autowired
    private PatientService patientService;

    @Value("${server.port}")
    private String serverPort;

    /**
     * GET: Lấy tất cả bệnh nhân
     */
    @GetMapping
    public ResponseEntity<List<PatientDTO>> getAllPatients() {
        logger.info("📋 [PORT: {}] GET /api/v1/patients - Lấy tất cả bệnh nhân", serverPort);
        List<PatientDTO> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    /**
     * GET: Lấy bệnh nhân theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PatientDTO> getPatientById(@PathVariable Long id) {
        logger.info("🔍 [PORT: {}] GET /api/v1/patients/{} - Lấy bệnh nhân theo ID", serverPort, id);
        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    /**
     * POST: Tạo mới bệnh nhân
     */
    @PostMapping
    public ResponseEntity<PatientDTO> createPatient(@RequestBody PatientDTO patientDTO) {
        logger.info("📝 [PORT: {}] POST /api/v1/patients - Tạo mới bệnh nhân", serverPort);
        logger.info("   Patient details: {}", patientDTO.getFullName());

        PatientDTO createdPatient = patientService.createPatient(patientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
    }

    /**
     * PUT: Cập nhật bệnh nhân
     */
    @PutMapping("/{id}")
    public ResponseEntity<PatientDTO> updatePatient(@PathVariable Long id, @RequestBody PatientDTO patientDTO) {
        logger.info("✏️ [PORT: {}] PUT /api/v1/patients/{} - Cập nhật bệnh nhân", serverPort, id);
        PatientDTO updatedPatient = patientService.updatePatient(id, patientDTO);
        return ResponseEntity.ok(updatedPatient);
    }

    /**
     * DELETE: Xóa bệnh nhân
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        logger.info("🗑️ [PORT: {}] DELETE /api/v1/patients/{} - Xóa bệnh nhân", serverPort, id);
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET: Tìm bệnh nhân theo số điện thoại
     */
    @GetMapping("/search/phone")
    public ResponseEntity<PatientDTO> searchByPhone(@RequestParam String phone) {
        logger.info("🔍 [PORT: {}] GET /api/v1/patients/search/phone?phone={}", serverPort, phone);
        PatientDTO patient = patientService.getPatientByPhoneNumber(phone);
        return ResponseEntity.ok(patient);
    }

    /**
     * GET: Tìm bệnh nhân theo tên
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<PatientDTO>> searchByName(@RequestParam String name) {
        logger.info("🔍 [PORT: {}] GET /api/v1/patients/search/name?name={}", serverPort, name);
        List<PatientDTO> patients = patientService.getPatientsByName(name);
        return ResponseEntity.ok(patients);
    }
}