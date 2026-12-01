
package com.HospitalSys.HospitalSys.controller;

import com.HospitalSys.HospitalSys.model.Usuarios;
import com.HospitalSys.HospitalSys.service.UsuariosService;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UsuariosService usuariosService;

    public LoginController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    // Mostrar formulario de login
    @GetMapping("/login")
    public String login() {
        return "login/login";
    }

    // Validar inicio de sesión
    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String correo,
            @RequestParam String contrasena,
            HttpSession session,
            Model model) {

        Usuarios usuario = usuariosService
                .buscarPorCorreo(correo)
                .orElse(null);

        if (usuario == null ||
                !usuario.getContrasena().equals(contrasena) ||
                !"Activo".equalsIgnoreCase(usuario.getEstado())) {

            model.addAttribute("error",
                    "Correo o contraseña incorrectos, o usuario inactivo");

            return "login/login";
        }

        session.setAttribute("usuario", usuario);

        return "redirect:/view/inicio";
    }


    // Mostrar página principal
    @GetMapping("/view/inicio")
    public String inicio(HttpSession session, Model model) {

        Usuarios usuario = (Usuarios) session.getAttribute("usuario");

        // Verificar que exista una sesión
        if (usuario == null) {
            return "redirect:/login";
        }

        // Enviar los datos del usuario a la vista
        model.addAttribute("usuario", usuario);

        return "inicio/inicio";
    }


    // Cerrar sesión
    @GetMapping("/cerrarsesion")
    public String cerrarSesion(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
