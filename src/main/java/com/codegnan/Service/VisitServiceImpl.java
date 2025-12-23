package com.codegnan.Service;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codegnan.Dto.VisitDto;
import com.codegnan.Mapper.VisitMapper;
import com.codegnan.Repo.DoctorRepo;
import com.codegnan.Repo.PatientRepo;
import com.codegnan.Repo.VisitRepo;
import com.codegnan.entity.Doctor;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;
import com.codegnan.exception.InvalidDateFormatException;
import com.codegnan.exception.InvalidDoctorIdException;
import com.codegnan.exception.InvalidPatientIdException;
import com.codegnan.exception.InvalidVisitIdException;
@Service
public class VisitServiceImpl implements visitService {
	private static final Logger log =
			LoggerFactory.getLogger(VisitServiceImpl.class);
	private final VisitRepo visitRepo;
	private final PatientRepo patientRepo;
	private final DoctorRepo doctorRepo;
	private final VisitMapper visitMapper;
	public VisitServiceImpl(
			VisitRepo visitRepo,
			PatientRepo patientRepo,
			DoctorRepo doctorRepo,
			VisitMapper visitMapper) {
		this.visitRepo = visitRepo;
		this.patientRepo = patientRepo;
		this.doctorRepo = doctorRepo;
		this.visitMapper = visitMapper;
	}
	@Override
	@Transactional
	public VisitDto saveVisit(VisitDto visitDto) {
		log.info("Creating visit for patient {} and doctor {}",
				visitDto.getPid(), visitDto.getDid());
		Patient patient = null;
		try {
			patient = patientRepo.findById(visitDto.getPid())
					.orElseThrow(() -> {
						log.warn("Patient not found for visit, ID {}", visitDto.getPid());
						return new InvalidPatientIdException(
								"Patient ID " + visitDto.getPid() + " not found");
					});
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Doctor doctor = null;
		try {
			doctor = doctorRepo.findById(visitDto.getDid())
					.orElseThrow(() -> {
						log.warn("Doctor not found for visit, ID {}", visitDto.getDid());
						return new InvalidDoctorIdException(
								"Doctor ID " + visitDto.getDid() + " not found");
					});
		} catch (InvalidDoctorIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Visit visit = visitMapper.toEntity(visitDto);
		visit.setPatient(patient);
		visit.setDoctor(doctor);
		Visit saved = visitRepo.save(visit);
		log.debug("Visit created with ID {}", saved.getId());
		return visitMapper.toDto(saved);
	}
	@Override
	public List<VisitDto> findVisits() {
		log.info("Fetching all visits");
		List<VisitDto> list = visitRepo.findAll()
				.stream()
				.map(visitMapper::toDto)
				.collect(Collectors.toList());
		log.debug("Total visits found: {}", list.size());
		return list;
	}
	public VisitDto findVisitById(Integer id) {
		log.info("Fetching visit with ID {}", id);
		Visit visit = null;
		try {
			visit = visitRepo.findById(id)
					.orElseThrow(() -> {
						log.warn("Visit not found with ID {}", id);
						return new InvalidVisitIdException(
								"Visit ID " + id + " not found");
					});
		} catch (InvalidVisitIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return visitMapper.toDto(visit);
	}
	@Override
	@Transactional
	public VisitDto editVisit(VisitDto visitDto) {
		Integer id = visitDto.getVisitRef();
		log.info("Updating visit with ID {}", id);
		Visit existing = null;
		try {
			existing = visitRepo.findById(id)
					.orElseThrow(() -> {
						log.warn("Visit not found for update, ID {}", id);
						return new InvalidVisitIdException(
								"Visit ID " + id + " not found");
					});
		} catch (InvalidVisitIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Patient patient = null;
		try {
			patient = patientRepo.findById(visitDto.getPid())
					.orElseThrow(() -> {
						log.warn("Patient not found for visit update, ID {}", visitDto.getPid());
						return new InvalidPatientIdException(
								"Patient ID " + visitDto.getPid() + " not found");
					});
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Doctor doctor = null;
		try {
			doctor = doctorRepo.findById(visitDto.getDid())
					.orElseThrow(() -> {
						log.warn("Doctor not found for visit update, ID {}", visitDto.getDid());
						return new InvalidDoctorIdException(
								"Doctor ID " + visitDto.getDid() + " not found");
					});
		} catch (InvalidDoctorIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			existing.setDate(visitDto.getVisitDateStr());
		} catch (InvalidDateFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		existing.setDisease(visitDto.getDiagnosis());
		existing.setWeight(visitDto.getWtKg());
		existing.setTemperature(visitDto.getTempC());
		existing.setBp(visitDto.getBpValue());
		existing.setModeOfPayment(visitDto.getPaymentType());
		existing.setPatient(patient);
		existing.setDoctor(doctor);
		Visit updated = visitRepo.save(existing);
		log.debug("Visit updated successfully with ID {}", updated.getId());
		return visitMapper.toDto(updated);
	}
	@Transactional
	public VisitDto deleteVisit(Integer id) {
		log.info("Deleting visit with ID {}", id);
		Visit visit = null;
		try {
			visit = visitRepo.findById(id)
					.orElseThrow(() -> {
						log.warn("Visit not found for delete, ID {}", id);
						return new InvalidVisitIdException(
								"Visit ID " + id + " not found");
					});
		} catch (InvalidVisitIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		visitRepo.delete(visit);
		log.debug("Visit deleted with ID {}", id);
		return visitMapper.toDto(visit);
	}
	@Override
	public List<VisitDto> findVisitsByPatientId(Integer PatientId) {
		log.info("fetching the  visits patient od {}",PatientId);
		Patient patient = null;
		try {
			patient = patientRepo.findById(PatientId).orElseThrow(()->{
				log.warn("Patient id not found the visits id {}",PatientId);
				return new InvalidPatientIdException("Patient id"+PatientId+"Not Found");
				
			});
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<VisitDto> list = visitRepo.findAllByPatient(patient)
				.stream().map(visitMapper::toDto).collect(Collectors.toList());
		log.debug("Found visits for Patient id {}",list.size(),PatientId);
		return list;
	}
	@Override
	public List<VisitDto> findVisitsByDoctorId(Integer DoctorId) {
		
		log.info("fetching the  visits patient od {}",DoctorId);
		Patient patient = null;
		try {
			patient = patientRepo.findById(DoctorId).orElseThrow(()->{
				log.warn("Patient id not found the visits id {}",DoctorId);
				return new InvalidPatientIdException("Patient id"+DoctorId+"Not Found");
				
			});
		} catch (InvalidPatientIdException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<VisitDto> list = visitRepo.findAllByPatient(patient)
				.stream().map(visitMapper::toDto).collect(Collectors.toList());
		log.debug("Found visits for Patient id {}",list.size(),DoctorId);
		return list;
	}
	

	}




