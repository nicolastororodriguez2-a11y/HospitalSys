package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.HistoriaClinica;
import com.HospitalSys.HospitalSys.repository.HistoriaClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historiaClinica")
public class HistoriaClinicaController {
    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepository;

    @GetMapping
    public List<HistoriaClinica> getAll(){
        return historiaClinicaRepository.findAll();
    }
    @GetMapping("/{id}")
    public HistoriaClinica getById(@PathVariable Long id){
        return historiaClinicaRepository.findById(id).orElse(null);
    }
    @PostMapping
    public HistoriaClinica create(@RequestBody HistoriaClinica historiaClinica){
        return historiaClinicaRepository.save(historiaClinica);
    }
    @PutMapping("/{id}")
    public HistoriaClinica update(@PathVariable Long id, @RequestBody HistoriaClinica historiaClinica){
        historiaClinica.setId_historia(id);
        return historiaClinicaRepository.save(historiaClinica);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        historiaClinicaRepository.deleteById(id);
    }
}
