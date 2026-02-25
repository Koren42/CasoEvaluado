package com.example.demo.controller;

import com.example.demo.domain.Reunion;
import com.example.demo.service.ReunionService;
import com.example.demo.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reuniones")
public class ReunionController {

    private final ReunionService reunionService;
    private final SalaService salaService;

    public ReunionController(ReunionService reunionService, SalaService salaService) {
        this.reunionService = reunionService;
        this.salaService = salaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reuniones", reunionService.findAll());
        model.addAttribute("salaMap", salaService.getIdNombreMap());
        return "reuniones/list";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("reunion", new Reunion());
        model.addAttribute("salas", salaService.findAll());
        return "reuniones/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("reunion") Reunion reunion,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("salas", salaService.findAll());
            return "reuniones/form";
        }

        try {
            reunionService.create(reunion);
        } catch (RuntimeException ex) {
            model.addAttribute("salas", salaService.findAll());
            model.addAttribute("error", ex.getMessage());
            return "reuniones/form";
        }
        
        if (salaService.findAll().isEmpty()) {
            model.addAttribute("error", "Primero debe registrar al menos una sala.");
            model.addAttribute("reuniones", reunionService.findAll());
            model.addAttribute("salaMap", salaService.getIdNombreMap());
            return "reuniones/list";
        }

        redirectAttributes.addFlashAttribute("success", "Reunión creada correctamente");
        return "redirect:/reuniones";
    }
}