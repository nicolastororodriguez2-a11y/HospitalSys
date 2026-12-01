
package com.HospitalSys.HospitalSys.service;

import com.HospitalSys.HospitalSys.model.Usuarios;
import com.HospitalSys.HospitalSys.repository.UsuariosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuariosService {

    private final UsuariosRepository usuariosRepository;

    public UsuariosService(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    public List<Usuarios> listar() {
        return usuariosRepository.findAll();
    }

    public Optional<Usuarios> buscarPorCorreo(String correo) {
        return usuariosRepository.findByCorreo(correo);
    }

    public Optional<Usuarios> buscarPorId(Long id) {
        return usuariosRepository.findById(id);
    }

    public Usuarios guardar(Usuarios usuario) {
        return usuariosRepository.save(usuario);
    }

    public void eliminar(Long id) {
        usuariosRepository.deleteById(id);
    }
}
