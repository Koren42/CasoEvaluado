
package com.example.demo.controller;

import com.example.demo.domain.Sala;
import com.example.demo.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("salas", salaService.findAll());
        return "salas/list";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("sala", new Sala());
        return "salas/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("sala") Sala sala,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "salas/form";
        }

        salaService.create(sala);
        redirectAttributes.addFlashAttribute("success", "Sala creada correctamente");
        return "redirect:/salas";
    }
}
