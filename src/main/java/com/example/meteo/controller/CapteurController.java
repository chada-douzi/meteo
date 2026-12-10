
package com.example.meteo.controller;

import com.example.meteo.dto.CapteurForm;
import com.example.meteo.model.Capteur;
import com.example.meteo.model.Emplacement;
import com.example.meteo.service.CapteurService;
import com.example.meteo.service.EmplacementService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/capteurs")
public class CapteurController {

    private final CapteurService capteurService;
    private final EmplacementService emplacementService;

    public CapteurController(
            CapteurService capteurService,
            EmplacementService emplacementService) {
        this.capteurService = capteurService;
        this.emplacementService = emplacementService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("capteurs", capteurService.getAllCapteurs());
        return "capteurs/liste";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("capteurForm", new CapteurForm());
        chargerEmplacements(model);
        model.addAttribute("mode", "ajout");
        return "capteurs/formulaire";
    }

    @PostMapping("/nouveau")
    public String ajouter(
            @Valid @ModelAttribute("capteurForm") CapteurForm form,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            chargerEmplacements(model);
            model.addAttribute("mode", "ajout");
            return "capteurs/formulaire";
        }

        try {
            Emplacement emplacement =
                    emplacementService.getEmplacementById(form.getEmplacementId());

            Capteur capteur = convertirEnCapteur(form, emplacement);
            capteurService.addCapteur(capteur);

            redirectAttributes.addFlashAttribute(
                    "success", "Capteur ajouté avec succès.");

            return "redirect:/capteurs";

        } catch (IllegalArgumentException ex) {
            result.reject("capteur.error", ex.getMessage());
            chargerEmplacements(model);
            model.addAttribute("mode", "ajout");
            return "capteurs/formulaire";
        }
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable String id, Model model) {
        Capteur capteur = capteurService.getCapteurById(id);

        CapteurForm form = new CapteurForm();
        form.setId(capteur.getId());
        form.setNom(capteur.getNom());
        form.setType(capteur.getType());
        form.setActif(capteur.isActif());
        form.setEmplacementId(capteur.getEmplacement().getId());

        model.addAttribute("capteurForm", form);
        chargerEmplacements(model);
        model.addAttribute("mode", "modification");

        return "capteurs/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String enregistrerModification(
            @PathVariable String id,
            @Valid @ModelAttribute("capteurForm") CapteurForm form,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            chargerEmplacements(model);
            model.addAttribute("mode", "modification");
            return "capteurs/formulaire";
        }

        try {
            Emplacement emplacement =
                    emplacementService.getEmplacementById(form.getEmplacementId());

            Capteur capteur = convertirEnCapteur(form, emplacement);
            capteurService.updateCapteur(id, capteur);

            redirectAttributes.addFlashAttribute(
                    "success", "Capteur modifié avec succès.");

            return "redirect:/capteurs";

        } catch (IllegalArgumentException ex) {
            result.reject("capteur.error", ex.getMessage());
            chargerEmplacements(model);
            model.addAttribute("mode", "modification");
            return "capteurs/formulaire";
        }
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(
            @PathVariable String id,
            RedirectAttributes redirectAttributes) {

        try {
            capteurService.deleteCapteur(id);
            redirectAttributes.addFlashAttribute(
                    "success", "Capteur supprimé avec succès.");

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/capteurs";
    }

    private Capteur convertirEnCapteur(
            CapteurForm form, Emplacement emplacement) {

        Capteur capteur = new Capteur();
        capteur.setId(form.getId());
        capteur.setNom(form.getNom());
        capteur.setType(form.getType());
        capteur.setActif(form.isActif());
        capteur.setEmplacement(emplacement);

        return capteur;
    }

    private void chargerEmplacements(Model model) {
        model.addAttribute(
                "emplacements", emplacementService.getAllEmplacements());
    }
}
