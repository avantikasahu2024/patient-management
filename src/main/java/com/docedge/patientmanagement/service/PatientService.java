package com.docedge.patientmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.docedge.patientmanagement.entity.Patient;
import com.docedge.patientmanagement.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    // Constructor Injection
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // CREATE
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // READ ALL
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // READ BY ID
    public Patient getPatientById(Long id) {

        var result= patientRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Patient not found with ID: " + id
                    )
                );
        return result;
    }

    // UPDATE
    public Patient updatePatient(Long id, Patient patient) {

        Patient existingPatient = getPatientById(id);

        existingPatient.setName(patient.getName());
        existingPatient.setEmail(patient.getEmail());
        existingPatient.setPhone(patient.getPhone());
        existingPatient.setAge(patient.getAge());
        existingPatient.setGender(patient.getGender());

        return patientRepository.save(existingPatient);
    }

    // DELETE
    public void deletePatient(Long id) {

        Patient existingPatient = getPatientById(id);

        patientRepository.delete(existingPatient);
    }
    

 // PATCH - Partial Update
 public Patient patchPatient(Long id, Patient patient) {

     Patient existingPatient = getPatientById(id);

     if (patient.getName() != null) {
         existingPatient.setName(patient.getName());
     }

     if (patient.getEmail() != null) {
         existingPatient.setEmail(patient.getEmail());
     }

     if (patient.getPhone() != null) {
         existingPatient.setPhone(patient.getPhone());
     }

     if (patient.getAge() != null) {
         existingPatient.setAge(patient.getAge());
     }

     if (patient.getGender() != null) {
         existingPatient.setGender(patient.getGender());
     }

     return patientRepository.save(existingPatient);
 }

}
