package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.AgendarCitas;
import com.HospitalSys.HospitalSys.repository.AgendarCitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AgendarCitasView {
    @Autowired
    private AgendarCitaRepository agendarCitaRepository;

    @GetMapping("/view/agendarcitas")
    public String lista(Model model){
        model.addAttribute("agendarcitas",agendarCitaRepository.findAll());
        return "agendarcitas/list";
    }
    @GetMapping("/view/agendarcitas/form")
    public String form(Model model){
        model.addAttribute("agendarcitas",new AgendarCitas());
        return "agendarcitas/form";
    }
    @PostMapping("/view/agendarcitas/save")
    public String save(@ModelAttribute AgendarCitas agendarCitas, RedirectAttributes ra){
        agendarCitaRepository.save(agendarCitas);
        ra.addFlashAttribute("agendarcitas","Cita agendada con exito");
        return "redirect:/view/agendarcitas";
    }
    @GetMapping("/view/agendarcitas/update/{id}")
    public String update(@PathVariable Long id,Model model){
        AgendarCitas agendarCitas=agendarCitaRepository.findById(id).orElse(null);
        if (agendarCitas==null){
            return "redirect:/view/agendarcitas";
        }
        model.addAttribute("agendarcitas",agendarCitas);
        return "agendarcitas/form";
    }
    @PostMapping("/view/agendarcitas/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        agendarCitaRepository.deleteById(id);
        ra.addFlashAttribute("message","Cita eliminada con exito");
        return "redirect:/view/agendarcitas";
    }


}
