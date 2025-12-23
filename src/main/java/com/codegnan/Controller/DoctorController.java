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

import com.codegnan.Dto.DoctorDto;
import com.codegnan.Dto.VisitDto;
import com.codegnan.Service.DoctorService;
import com.codegnan.Service.visitService;
import com.codegnan.exception.InvalidDoctorIdException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctors")
@CrossOrigin
public class DoctorController {
	private static final Logger Log = LoggerFactory.getLogger(DoctorController.class);
	private final DoctorService doctorService;
	private final visitService visitservice;
	public DoctorController(DoctorService doctorService, visitService visitservice) {
		super();
		this.doctorService = doctorService;
		this.visitservice = visitservice;
	}
	
	@GetMapping
	public List<DoctorDto> getAllDoctors(){
		Log.info("GET/doctors");
		return doctorService.findAllDoctors();
	}
	@GetMapping("/{id}")
	public DoctorDto getDoctorById(@PathVariable Integer id) {
		Log.info("GET/doctors/{}",id);
		return doctorService.findDoctorById(id);
	}
	@PostMapping
	public ResponseEntity<DoctorDto> createDoctor(@Valid @RequestBody DoctorDto doctordto){
		Log.info("Post/doctors");
		DoctorDto saved = doctorService.hireDoctor(doctordto);
		Log.debug("Doctor Creaed With id {}",saved.getDoctorId());
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	@PutMapping("/{id}")
	public DoctorDto updateDoctor(@PathVariable Integer id,@Valid @RequestBody DoctorDto doctorDto) throws InvalidDoctorIdException {
		Log.info("Updating the Doctor Mate {}",id);
		if(doctorDto.getDoctorId()==null||!id.equals(doctorDto.getDoctorId())) {
			Log.warn("Doctor Id Mismatch :Path={}",id,doctorDto.getDoctorId());
			throw new InvalidDoctorIdException("Doctor Id In patrh and Body Must Match");
			
		}
		return doctorService.updateDoctor(doctorDto);
		
	}
	@DeleteMapping("/{id}")
	public void deleteDoctor(@PathVariable Integer id) {
		Log.info("Delete/doctors/{}",id);
		 doctorService.deleteDoctor(id);
		
	}
	@GetMapping("/{id}/visits")
	public List<VisitDto> getVisitByDoctor(@PathVariable Integer id){
		Log.info("GET/doctors/{}/visits",id);
		return visitservice.findVisitsByDoctorId(id);
	}

}
