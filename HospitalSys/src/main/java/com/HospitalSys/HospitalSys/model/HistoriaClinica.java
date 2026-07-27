package com.HospitalSys.HospitalSys.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "historiaClinica")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_historia;

    @NotNull(message = "La fecha es obligatorio")
    private LocalDate fecha;

    @NotBlank(message = "El diagnostico es obligatorio")
    private String diagnostico;

    @NotBlank(message = "El tratamiento es obligatorio" )
    private String tratamiento;

    @NotBlank(message = "La observacion es obligatorio")
    private String observacion;
}
