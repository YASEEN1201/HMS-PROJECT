package com.codegnan.Service;

import java.util.List;

import com.codegnan.Dto.PatientDto;
import com.codegnan.Dto.VisitDto;

public interface PatientService {

    PatientDto savePatient(PatientDto patientDto);

    PatientDto findPatientById(Integer id);

    List<PatientDto> findAllPatient();

    PatientDto updatePatient(PatientDto patientDto);

    void deletePatient(Integer id);
}
