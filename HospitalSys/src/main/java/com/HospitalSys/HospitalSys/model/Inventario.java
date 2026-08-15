package com.HospitalSys.HospitalSys.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "inventario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_producto;

    @NotBlank(message = "El nombre es obligatorio")
    private  String nombre;

    @NotBlank(message = "La categoria es obligatorio")
    private String categoria;

    @NotNull(message = "La cantidad es obligatorio")
    private Integer cantidad;

    @NotNull(message = "La fecha de vencimiento es obligatorio")
    private LocalDate fechaVencimiento;

    @NotBlank(message = "El provedor es obligatorio")
    private String provedor;

    @NotNull(message = "El precio es obligatorio")
    private Integer precio;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;
}
