
package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.Usuarios;
import com.HospitalSys.HospitalSys.service.UsuariosService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {

    private final UsuariosService usuariosService;

    public UsuariosController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    // Consultar todos los usuarios
    @GetMapping
    public List<Usuarios> getAll() {
        return usuariosService.listar();
    }

    // Consultar usuario por ID
    @GetMapping("/{id}")
    public Usuarios getById(@PathVariable Long id) {
        return usuariosService.buscarPorId(id).orElse(null);
    }

    // Agregar usuario
    @PostMapping
    public Usuarios create(@RequestBody Usuarios usuarios) {
        return usuariosService.guardar(usuarios);
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public Usuarios update(@PathVariable Long id,
                           @RequestBody Usuarios usuarios) {

        usuarios.setId_usuarios(id);
        return usuariosService.guardar(usuarios);
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        usuariosService.eliminar(id);
    }
}
