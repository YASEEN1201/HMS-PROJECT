package com.codegnan.Service;

import java.util.List;

import com.codegnan.Dto.DoctorDto;

public interface DoctorService {

    DoctorDto hireDoctor(DoctorDto doctorDto);

    DoctorDto findDoctorById(Integer id);

    List<DoctorDto> findAllDoctors();

    DoctorDto updateDoctor(DoctorDto doctorDto);

    void deleteDoctor(Integer id);
}
