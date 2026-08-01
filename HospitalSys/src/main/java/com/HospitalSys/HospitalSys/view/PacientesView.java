package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.Pacientes;
import com.HospitalSys.HospitalSys.repository.PacientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PacientesView {
    @Autowired
    private PacientesRepository pacientesRepository;

    @GetMapping("/view/pacientes")
    public String lista(Model model){
        model.addAttribute("pacientes",pacientesRepository.findAll());
        return "pacientes/list";
    }
    @GetMapping("/view/pacientes/form")
    public String form(Model model){
        model.addAttribute("pacientes",new Pacientes());
        return "pacientes/form";
    }

    //Creacion de datos
    @PostMapping("/view/pacientes/save")
    public String save(@ModelAttribute Pacientes pacientes, RedirectAttributes ra){
        pacientesRepository.save(pacientes);
        ra.addFlashAttribute("message","Paciente creado con exito");
        return "redirect:/view/pacientes";
    }
    @GetMapping("/view/pacientes/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Pacientes pacientes=pacientesRepository.findById(id).orElse(null);
        if(pacientes==null){
            return "redirect:/view/pacientes";
        }
        model.addAttribute("pacientes",pacientes);
        return "pacientes/form";
    }
    @PostMapping("/view/pacientes/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        pacientesRepository.deleteById(id);
        ra.addFlashAttribute("message","Paciente eliminado con exito");
        return "redirect:/view/pacientes";
    }
}


