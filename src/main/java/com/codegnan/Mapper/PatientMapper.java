package com.codegnan.Mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import com.codegnan.Dto.PatientDto;
import com.codegnan.entity.Patient;
import com.codegnan.entity.Visit;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PatientMapper {

    // ===============================
    // Entity ---> DTO
    // ===============================
    @Mapping(source = "id", target = "patientId")
    @Mapping(source = "email", target = "emailAddress")
    @Mapping(source = "mobile", target = "phone")
    @Mapping(source = "regDate", target = "registrationDateStr", dateFormat = "dd-MM-yyyy")
    @Mapping(source = "age", target = "patientAge")
    @Mapping(source = "visits", target = "encounterIds", qualifiedByName = "visitIds")
    PatientDto toDto(Patient patient);

    // ===============================
    // DTO ---> Entity
    // ===============================
    @Mapping(source = "patientId", target = "id")
    @Mapping(source = "emailAddress", target = "email")
    @Mapping(source = "phone", target = "mobile")
    @Mapping(source = "registrationDateStr", target = "regDate", dateFormat = "dd-MM-yyyy")
    @Mapping(source = "patientAge", target = "age")
    @Mapping(target = "visits", ignore = true)
    Patient toEntity(PatientDto dto);

    // ===============================
    // Custom mapper for Visit IDs
    // ===============================
    @Named("visitIds")
    default List<Integer> mapVisitIds(List<Visit> visits) {
        if (visits == null) {
            return null;
        }
        return visits.stream()
                .map(Visit::getId)
                .collect(Collectors.toList());
    }
}
