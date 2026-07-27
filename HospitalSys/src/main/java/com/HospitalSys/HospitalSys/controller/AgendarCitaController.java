package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.AgendarCitas;
import com.HospitalSys.HospitalSys.repository.AgendarCitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class AgendarCitaController {
    @Autowired
    private AgendarCitaRepository agendarCitaRepository;

    @GetMapping
    public List<AgendarCitas> getAll(){
        return agendarCitaRepository.findAll();
    }
    @GetMapping("/{id}")
    public AgendarCitas getById(@PathVariable Long id){
        return agendarCitaRepository.findById(id).orElse(null);
    }
    @PostMapping
    public AgendarCitas create(@RequestBody AgendarCitas agendarCitas){
        return agendarCitaRepository.save(agendarCitas);
    }
    @PutMapping("/{id}")
    public AgendarCitas update(@PathVariable Long id, @RequestBody AgendarCitas agendarCitas){
        agendarCitas.setId_cita(id);
        return agendarCitaRepository.save(agendarCitas);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        agendarCitaRepository.deleteById(id);
    }

}
