package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.AgendarCitas;
import com.HospitalSys.HospitalSys.model.HistoriaClinica;
import com.HospitalSys.HospitalSys.repository.HistoriaClinicaRepository;
import org.hibernate.boot.internal.Abstract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HistoriaClinicaView {
    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepository;

    @GetMapping("/view/historiaclinica")
    public String lista(Model model){
        model.addAttribute("historiaclinica", historiaClinicaRepository.findAll());
        return "historiaclinica/list";
    }
    @GetMapping("/view/historiaclinica/form")
    public String form(Model model){
        model.addAttribute("historiaclinica", new HistoriaClinica());
        return "historiaclinica/form";
    }
    @PostMapping("/view/historiaclinica/save")
    public String save(@ModelAttribute HistoriaClinica historiaClinica, RedirectAttributes ra){
        historiaClinicaRepository.save(historiaClinica);
        ra.addFlashAttribute("message","Historia clinica creada con exito");
        return "redirect:/view/historiaclinica";
    }
    @GetMapping("/view/historiaclinica/update/{id}")
    public String update(@PathVariable Long id, Model model){
        HistoriaClinica historiaClinica=historiaClinicaRepository.findById(id).orElse(null);
        if (historiaClinica==null){
            return "redirect:/view/historiaclinica";
        }
        model.addAttribute("historiaclinica",historiaClinica);
        return "historiaclinica/form";
    }
    @PostMapping("/view/historiaclinica/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        historiaClinicaRepository.deleteById(id);
        ra.addFlashAttribute("message","Historiaclinica eliminada con exito");
        return "redirect:/view/historiaclinica";
    }
}
