package com.ehr.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Data Models
record LabResults(int glucose, double egfr, int cholesterol) {}
record Patient(String patient_id, Demographics demographics, LabResults lab_results, List<String> medical_history) {}
record Demographics(String name, int age, String sex) {}


@RestController
public class PatientDataController {

    private static final Map<String, Patient> MOCK_PATIENT_DB = new HashMap<>();

    static {
        // Patient 123: High Risk (Stage 4 CKD)
        MOCK_PATIENT_DB.put("patient_123", new Patient("patient_123", new Demographics("John Doe", 58, "Male"), new LabResults(160, 25, 220), List.of("Hypertension")));
        // Patient 456: Low Risk (Normal)
        MOCK_PATIENT_DB.put("patient_456", new Patient("patient_456", new Demographics("Jane Smith", 45, "Female"), new LabResults(95, 95, 180), List.of("None")));
        // Patient 789: Moderate Risk (Stage 3a CKD)
        MOCK_PATIENT_DB.put("patient_789", new Patient("patient_789", new Demographics("Peter Jones", 62, "Male"), new LabResults(120, 55, 195), List.of("High Cholesterol")));

    }

    @GetMapping("/{patientId}")
    public ResponseEntity<Patient> getPatientData(@PathVariable String patientId) {
        Patient patient = MOCK_PATIENT_DB.get(patientId);

        if (patient != null) {
            return ResponseEntity.ok(patient);
        } else {
            throw new PatientNotFoundException("Patient with ID '" + patientId + "' not found.");
        }
    }
}


@ResponseStatus(HttpStatus.NOT_FOUND)
class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String message) {
        super(message);
    }
}