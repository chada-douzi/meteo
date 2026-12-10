
package com.example.meteo.controller;

import com.example.meteo.model.Emplacement;
import com.example.meteo.service.EmplacementService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/emplacements")
public class EmplacementController {

    private final EmplacementService emplacementService;

    public EmplacementController(EmplacementService emplacementService) {
        this.emplacementService = emplacementService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute(
                "emplacements", emplacementService.getAllEmplacements());
        return "emplacements/liste";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("emplacement", new Emplacement());
        model.addAttribute("mode", "ajout");
        return "emplacements/formulaire";
    }

    @PostMapping("/nouveau")
    public String ajouter(
            @Valid @ModelAttribute("emplacement") Emplacement emplacement,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("mode", "ajout");
            return "emplacements/formulaire";
        }

        emplacementService.addEmplacement(emplacement);

        redirectAttributes.addFlashAttribute(
                "success", "Emplacement ajouté avec succès.");

        return "redirect:/emplacements";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(
            @PathVariable Long id,
            Model model) {

        Emplacement emplacement =
                emplacementService.getEmplacementById(id);

        model.addAttribute("emplacement", emplacement);
        model.addAttribute("mode", "modification");

        return "emplacements/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String enregistrerModification(
            @PathVariable Long id,
            @Valid @ModelAttribute("emplacement") Emplacement emplacement,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("mode", "modification");
            return "emplacements/formulaire";
        }

        try {
            emplacementService.updateEmplacement(id, emplacement);

            redirectAttributes.addFlashAttribute(
                    "success", "Emplacement modifié avec succès.");

            return "redirect:/emplacements";

        } catch (IllegalArgumentException ex) {
            result.reject("emplacement.error", ex.getMessage());
            model.addAttribute("mode", "modification");
            return "emplacements/formulaire";
        }
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            emplacementService.deleteEmplacement(id);

            redirectAttributes.addFlashAttribute(
                    "success", "Emplacement supprimé avec succès.");

        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/emplacements";
    }
}
