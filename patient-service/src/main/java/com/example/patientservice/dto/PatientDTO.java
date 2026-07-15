package com.medical.patient.dto;

import com.medical.patient.model.Patient;
import java.time.LocalDate;

public class PatientDTO {
    private Long id;
    private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String phoneNumber;
    private String address;
    private String medicalHistory;

    // Constructors
    public PatientDTO() {}

    public PatientDTO(Long id, String fullName, LocalDate dateOfBirth, String gender,
                      String phoneNumber, String address, String medicalHistory) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.medicalHistory = medicalHistory;
    }

    // Convert từ Entity sang DTO
    public static PatientDTO fromEntity(Patient patient) {
        if (patient == null) {
            return null;
        }
        return new PatientDTO(
                patient.getId(),
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getPhoneNumber(),
                patient.getAddress(),
                patient.getMedicalHistory()
        );
    }

    // Convert từ DTO sang Entity
    public Patient toEntity() {
        return new Patient(
                this.fullName,
                this.dateOfBirth,
                this.gender,
                this.phoneNumber,
                this.address,
                this.medicalHistory
        );
    }

    // GETTERS và SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}