package com.docedge.patientmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.docedge.patientmanagement.entity.Patient;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

}
