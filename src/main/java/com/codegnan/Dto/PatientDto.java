package com.codegnan.Dto;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientDto extends PersonDto {

    private Integer patientId;

    @NotBlank(message = "Registration date is required")
    @Pattern(
        regexp = "^\\d{2}-\\d{2}-\\d{4}$",
        message = "Date must be in dd-MM-yyyy format"
    )
    private String registrationDateStr;

    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 120, message = "Invalid age")
    private Integer patientAge;

    private List<Integer> encounterIds;
}
