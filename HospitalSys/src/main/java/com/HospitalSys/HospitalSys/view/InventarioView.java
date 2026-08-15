package com.HospitalSys.HospitalSys.view;

import com.HospitalSys.HospitalSys.model.HistoriaClinica;
import com.HospitalSys.HospitalSys.model.Inventario;
import com.HospitalSys.HospitalSys.repository.HistoriaClinicaRepository;
import com.HospitalSys.HospitalSys.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InventarioView {
    @Autowired
    private InventarioRepository inventarioRepository;

    @GetMapping("/view/inventario")
    public String lista(Model model){
        model.addAttribute("inventario", inventarioRepository.findAll());
        return "inventario/list";
    }
    @GetMapping("/view/inventario/form")
    public String form(Model model){
        model.addAttribute("inventario", new Inventario());
        return "inventario/form";
    }
    @PostMapping("/view/inventario/save")
    public String save(@ModelAttribute Inventario inventario, RedirectAttributes ra){
        inventarioRepository.save(inventario);
        ra.addFlashAttribute("message","Inventario creada con exito");
        return "redirect:/view/inventario";
    }
    @GetMapping("/view/inventario/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Inventario inventario=inventarioRepository.findById(id).orElse(null);
        if (inventario==null){
            return "redirect:/view/inventario";
        }
        model.addAttribute("inventario",inventario);
        return "inventario/form";
    }
    @PostMapping("/view/inventario/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        inventarioRepository.deleteById(id);
        ra.addFlashAttribute("message","Inventario eliminada con exito");
        return "redirect:/view/inventario";
    }
}
