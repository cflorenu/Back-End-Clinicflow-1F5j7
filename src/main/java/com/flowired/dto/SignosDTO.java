package com.flowired.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class SignosDTO {

    @EqualsAndHashCode.Include
    private Integer idSignos;

    @NotNull
    private PatientDTO patient;

    @NotNull
    private LocalDate signosDate;

    @NotNull
    @DecimalMin("30.0")
    @DecimalMax("45.0")
    private Double temperature;

    @NotNull
    @Min(20)
    @Max(250)
    private Integer pulse;

    @NotNull
    @Min(5)
    @Max(80)
    private Integer respiratoryRate;
}
