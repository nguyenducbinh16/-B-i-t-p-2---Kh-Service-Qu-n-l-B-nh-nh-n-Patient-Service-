package com.medical.patient.repository;

import com.medical.patient.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Tìm bệnh nhân theo số điện thoại
    Optional<Patient> findByPhoneNumber(String phoneNumber);

    // Tìm bệnh nhân theo tên (gần đúng)
    List<Patient> findByFullNameContainingIgnoreCase(String fullName);

    // Tìm bệnh nhân theo giới tính
    List<Patient> findByGender(String gender);

    // Kiểm tra số điện thoại đã tồn tại
    boolean existsByPhoneNumber(String phoneNumber);
}