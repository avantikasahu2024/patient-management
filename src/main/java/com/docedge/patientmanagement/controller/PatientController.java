
package com.docedge.patientmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.docedge.patientmanagement.entity.Patient;
import com.docedge.patientmanagement.service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    // Constructor Injection
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // CREATE - POST
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }

    // READ ALL - GET
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    // READ BY ID - GET
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    // UPDATE - PUT
    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable Long id,
            @RequestBody Patient patient) {

        return patientService.updatePatient(id, patient);
    }

    // DELETE - DELETE
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return "Patient deleted successfully";
    }
    

	 // PATCH - Partial Update
	 @PatchMapping("/{id}")
	 public Patient patchPatient(
	         @PathVariable Long id,
	         @RequestBody Patient patient) {
	
	     return patientService.patchPatient(id, patient);
	 }

}
