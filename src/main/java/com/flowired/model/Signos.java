package com.flowired.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Signos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idSignos;

    @ManyToOne
    @JoinColumn(name = "id_patient", nullable = false, foreignKey = @ForeignKey(name = "FK_SIGNOS_PATIENT"))
    private Patient patient;

    @Column(nullable = false)
    private LocalDate signosDate;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private Integer pulse;

    @Column(nullable = false)
    private Integer respiratoryRate;
}
