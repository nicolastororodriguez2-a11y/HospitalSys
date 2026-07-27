package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.Inventario;
import com.HospitalSys.HospitalSys.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")

public class InventarioController {
    @Autowired
    private InventarioRepository inventarioRepository;

    @GetMapping
    public List<Inventario> getAll(){
        return inventarioRepository.findAll();
    }
    @GetMapping("/{id}")
    public Inventario getById(@PathVariable Long id){
        return inventarioRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Inventario create(@RequestBody Inventario inventario){
        return inventarioRepository.save(inventario);
    }
    @PutMapping("/{id}")
    public Inventario update(@PathVariable Long id, @RequestBody Inventario inventario){
        inventario.setId_producto(id);
        return inventarioRepository.save(inventario);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        inventarioRepository.deleteById(id);
    }
}
