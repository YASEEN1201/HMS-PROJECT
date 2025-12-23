package com.codegnan.Service;

import java.util.List;

import com.codegnan.Dto.VisitDto;

public interface visitService {
	public VisitDto saveVisit(VisitDto visitDto);
	public List<VisitDto> findVisits();
	public VisitDto findVisitById(Integer id);
	public VisitDto editVisit(VisitDto visitDto);
	public VisitDto deleteVisit(Integer id);
	public List<VisitDto> findVisitsByPatientId(Integer PatientId);
	public List<VisitDto> findVisitsByDoctorId(Integer DoctorId);
	

}
