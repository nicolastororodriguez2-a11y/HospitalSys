
package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.Usuarios;
import com.HospitalSys.HospitalSys.service.UsuariosService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuariosView {

    private final UsuariosService usuariosService;

    public UsuariosView(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping("/view/usuarios")
    public String lista(Model model) {
        model.addAttribute("usuarios", usuariosService.listar());
        return "usuarios/list";
    }

    @GetMapping("/view/usuarios/form")
    public String form(Model model) {
        model.addAttribute("usuarios", new Usuarios());
        return "usuarios/form";
    }

    @PostMapping("/view/usuarios/save")
    public String save(@ModelAttribute Usuarios usuarios,
                       RedirectAttributes ra) {

        usuariosService.guardar(usuarios);
        ra.addFlashAttribute("message", "Usuario creado con éxito");

        return "redirect:/view/usuarios";
    }

    @GetMapping("/view/usuarios/update/{id}")
    public String update(@PathVariable Long id, Model model) {

        Usuarios usuarios = usuariosService.buscarPorId(id).orElse(null);

        if (usuarios == null) {
            return "redirect:/view/usuarios";
        }

        model.addAttribute("usuarios", usuarios);
        return "usuarios/form";
    }

    @PostMapping("/view/usuarios/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {

        usuariosService.eliminar(id);
        ra.addFlashAttribute("message", "Usuario eliminado con éxito");

        return "redirect:/view/usuarios";
    }
}
