package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.Medico;
import com.HospitalSys.HospitalSys.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MedicoView {
    @Autowired
    private MedicoRepository medicoRepository;

    @GetMapping("/view/medico")
    public String lista(Model model){
        model.addAttribute("medicos", medicoRepository.findAll());
        return "medico/list";
    }
    @GetMapping("/view/medico/form")
    public String form(Model model){
        model.addAttribute("medico", new Medico());
        return "medico/form";
    }
    @PostMapping("/view/medico/save")
    public String save(@ModelAttribute Medico medico, RedirectAttributes ra){
        medicoRepository.save(medico);
        ra.addFlashAttribute("message","medico creado con exito");
        return "redirect:/view/medico";
    }
    @GetMapping("/view/medico/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Medico medico=medicoRepository.findById(id).orElse(null);
        if (medico==null){
            return "redirect:/view/medico";
        }
        model.addAttribute("medico",medico);
        return "medico/form";
    }
    @PostMapping("/view/medico/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        medicoRepository.deleteById(id);
        ra.addFlashAttribute("message","medico eliminado con exito");
        return "redirect:/view/medico";
    }
}
