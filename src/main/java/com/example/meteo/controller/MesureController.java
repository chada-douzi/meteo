
package com.example.meteo.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.meteo.model.Mesure;
import com.example.meteo.service.MesureService;

@Controller
@RequestMapping("/mesures")
public class MesureController {

    private final MesureService mesureService;

    public MesureController(MesureService mesureService) {
        this.mesureService = mesureService;
    }

    @GetMapping
    public String historique(
            @RequestParam(required = false) String capteurId,

            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
            LocalDateTime debut,

            @RequestParam(required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
            LocalDateTime fin,

            Model model) {

        // Normaliser l'identifiant saisi.
        if (capteurId != null) {
            capteurId = capteurId.trim();

            if (capteurId.isEmpty()) {
                capteurId = null;
            }
        }

        List<Mesure> mesures;

        // Étendre la borne de fin jusqu'à la dernière nanoseconde
        // de la minute sélectionnée.
        LocalDateTime finRecherche = fin == null
                ? null
                : fin.plusMinutes(1).minusNanos(1);

        // Une période doit comporter ses deux bornes.
        if ((debut == null && fin != null) ||
            (debut != null && fin == null)) {

            model.addAttribute(
                    "error",
                    "Veuillez renseigner les deux dates de la période.");

            mesures = mesureService.obtenirToutesLesMesures();

        } else if (debut != null && debut.isAfter(fin)) {

            model.addAttribute(
                    "error",
                    "La date de début doit être antérieure à la date de fin.");

            mesures = mesureService.obtenirToutesLesMesures();

        } else if (capteurId != null && debut != null) {

            mesures = mesureService.rechercherParCapteurEtPeriode(
                    capteurId, debut, finRecherche);

        } else if (capteurId != null) {

            mesures = mesureService.rechercherParCapteur(capteurId);

        } else if (debut != null) {

            mesures = mesureService.rechercherParPeriode(
                    debut, finRecherche);

        } else {

            mesures = mesureService.obtenirToutesLesMesures();
        }

        // Envoyer les résultats et les valeurs originales au formulaire.
        model.addAttribute("mesures", mesures);
        model.addAttribute("capteurId", capteurId);
        model.addAttribute("debut", debut);
        model.addAttribute("fin", fin);
        model.addAttribute("nombreMesures", mesures.size());

        return "mesures/historique";
    }
}
