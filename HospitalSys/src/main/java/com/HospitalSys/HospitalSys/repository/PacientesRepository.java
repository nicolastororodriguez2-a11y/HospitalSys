package com.HospitalSys.HospitalSys.repository;

import com.HospitalSys.HospitalSys.model.Pacientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacientesRepository extends JpaRepository<Pacientes, Long> {
}
