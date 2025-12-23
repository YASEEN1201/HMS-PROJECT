package com.codegnan.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codegnan.Dto.PatientDto;
import com.codegnan.Mapper.PatientMapper;
import com.codegnan.Repo.PatientRepo;
import com.codegnan.entity.Patient;
import com.codegnan.exception.InvalidDateFormatException;
import com.codegnan.exception.InvalidPatientIdException;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    private static final Logger log =
            LoggerFactory.getLogger(PatientServiceImpl.class);

    private final PatientRepo patientRepo;
    private final PatientMapper patientMapper;

    public PatientServiceImpl(PatientRepo patientRepo,
                              PatientMapper patientMapper) {
        this.patientRepo = patientRepo;
        this.patientMapper = patientMapper;
    }

    // ============================
    // Save Patient
    // ============================
    @Override
    public PatientDto savePatient(PatientDto patientDto) {

        log.info("Registering new patient");

        Patient patient = patientMapper.toEntity(patientDto);
        Patient saved = patientRepo.save(patient);

        log.debug("Patient registered with id {}", saved.getId());
        return patientMapper.toDto(saved);
    }

    // ============================
    // Find Patient by ID
    // ============================
    @Override
    public PatientDto findPatientById(Integer id) {

        log.info("Fetching patient with id {}", id);

        Patient patient = null;
		try {
			patient = patientRepo.findById(id)
			        .orElseThrow(() ->
			                new InvalidPatientIdException(
			                        "Patient id " + id + " not found")
			        );
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        return patientMapper.toDto(patient);
    }

    // ============================
    // Find All Patients
    // ============================
    @Override
    public List<PatientDto> findAllPatient() {

        log.info("Fetching all patients");

        List<PatientDto> list = patientRepo.findAll()
                .stream()
                .map(patientMapper::toDto)
                .collect(Collectors.toList());

        log.debug("Total patients found: {}", list.size());
        return list;
    }

    // ============================
    // Update Patient
    // ============================
    @Override
    @Transactional
    public PatientDto updatePatient(PatientDto patientDto) {

        Integer id = patientDto.getPatientId();
        log.info("Updating patient with id {}", id);

        Patient existing = null;
		try {
			existing = patientRepo.findById(id)
			        .orElseThrow(() ->
			                new InvalidPatientIdException(
			                        "Patient id " + id + " not found")
			        );
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        existing.setAge(patientDto.getPatientAge());
        try {
			existing.setRegDate(patientDto.getRegistrationDateStr());
		} catch (InvalidDateFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        Patient updated = patientRepo.save(existing);

        log.debug("Patient updated successfully with id {}", updated.getId());
        return patientMapper.toDto(updated);
    }

    // ============================
    // Delete Patient
    // ============================
    @Override
    @Transactional
    public void deletePatient(Integer id) {

        log.info("Deleting patient with id {}", id);

        Patient patient = null;
		try {
			patient = patientRepo.findById(id)
			        .orElseThrow(() ->
			                new InvalidPatientIdException(
			                        "Patient id " + id + " not found")
			        );
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        patientRepo.delete(patient);
        log.debug("Patient deleted successfully with id {}", id);
    }
}
