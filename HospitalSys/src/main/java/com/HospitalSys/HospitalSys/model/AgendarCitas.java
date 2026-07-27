package com.HospitalSys.HospitalSys.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "agendarCita")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgendarCitas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_cita;

    @NotNull(message = "La fecha es obligatorio")
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatorio")
    private LocalTime hora;

    @NotBlank(message = "El motivo es obligatorio")
    private String motivo;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;
}
