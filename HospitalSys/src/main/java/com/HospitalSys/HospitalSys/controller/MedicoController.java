package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.Medico;
import com.HospitalSys.HospitalSys.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medico")

public class MedicoController {
    @Autowired
    private MedicoRepository medicoRepository;

    @GetMapping
    public List<Medico> getAll(){
        return medicoRepository.findAll();
    }
    @GetMapping("/{id}")
    public Medico getById(@PathVariable Long id){
        return medicoRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Medico create(@RequestBody Medico medico){
        return medicoRepository.save(medico);
    }
    @PutMapping("/{id}")
    public Medico update(@PathVariable Long id, @RequestBody Medico medico){
        medico.setId_medico(id);
        return medicoRepository.save(medico);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        medicoRepository.deleteById(id);
    }
}
