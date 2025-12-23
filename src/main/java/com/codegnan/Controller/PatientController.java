package com.codegnan.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.Dto.PatientDto;
import com.codegnan.Dto.VisitDto;
import com.codegnan.Service.PatientService;
import com.codegnan.Service.visitService;
import com.codegnan.exception.InvalidPatientIdException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients")
@CrossOrigin
public class PatientController {

    private static final Logger log = LoggerFactory.getLogger(PatientController.class);

    private final PatientService patientService;
    private final visitService visitService;

    public PatientController(PatientService patientService, visitService visitService) {
        this.patientService = patientService;
        this.visitService = visitService;
    }

    @GetMapping
    public List<PatientDto> findAllPatients() {
        log.info("GET /patients");
        return patientService.findAllPatient();
    }

    @GetMapping("/{id}")
    public PatientDto getPatientById(@PathVariable Integer id) {
        log.info("GET /patients/{}", id);
        return patientService.findPatientById(id);
    }

    @PostMapping
    public ResponseEntity<PatientDto> createPatient(
            @Valid @RequestBody PatientDto patientDto) {

        log.info("POST /patients");
        PatientDto saved = patientService.savePatient(patientDto);
        log.debug("Patient created with ID {}", saved.getPatientId());

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public PatientDto updatePatient(
            @PathVariable Integer id,
            @Valid @RequestBody PatientDto patientDto) throws InvalidPatientIdException {

        log.info("PUT /patients/{}", id);

        if (patientDto.getPatientId() == null || !id.equals(patientDto.getPatientId())) {
            log.warn("Patient ID mismatch: path={}, body={}", id, patientDto.getPatientId());
            throw new InvalidPatientIdException("Patient ID in path and body must match");
        }

        return patientService.updatePatient(patientDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Integer id) {
        log.info("DELETE /patients/{}", id);
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/visits")
    public List<VisitDto> getVisitsByPatient(@PathVariable Integer id) {
        log.info("GET /patients/{}/visits", id);
        return visitService.findVisitsByPatientId(id);
    }
}
