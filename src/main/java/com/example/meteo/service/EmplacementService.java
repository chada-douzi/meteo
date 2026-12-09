
package com.example.meteo.service;

import com.example.meteo.model.Emplacement;
import com.example.meteo.repository.EmplacementRepository;
import com.example.meteo.repository.CapteurRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmplacementService {

    private final EmplacementRepository emplacementRepository;
    private final CapteurRepository capteurRepository;

    // Injection par constructeur
    public EmplacementService(
            EmplacementRepository emplacementRepository,
            CapteurRepository capteurRepository) {

        this.emplacementRepository = emplacementRepository;
        this.capteurRepository = capteurRepository;
    }

    // Récupérer tous les emplacements
    public List<Emplacement> getAllEmplacements() {
        return emplacementRepository.findAll();
    }

    // Rechercher un emplacement par ID
    public Emplacement getEmplacementById(Long id) {
        return emplacementRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Emplacement introuvable : " + id));
    }

    // Ajouter un emplacement
    public Emplacement addEmplacement(Emplacement emplacement) {

        if (emplacement == null) {
            throw new IllegalArgumentException(
                    "L'emplacement ne peut pas être null.");
        }

        if (emplacement.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel emplacement ne doit pas avoir d'identifiant.");
        }

        return emplacementRepository.save(emplacement);
    }

    // Modifier un emplacement
    public Emplacement updateEmplacement(
            Long id, Emplacement emplacement) {

        if (emplacement == null) {
            throw new IllegalArgumentException(
                    "L'emplacement ne peut pas être null.");
        }

        Emplacement ancienEmplacement = getEmplacementById(id);

        emplacement.setId(ancienEmplacement.getId());

        return emplacementRepository.save(emplacement);
    }

    // Supprimer un emplacement
    public void deleteEmplacement(Long id) {

        getEmplacementById(id);

        if (!capteurRepository.findByEmplacementId(id).isEmpty()) {
            throw new IllegalStateException(
                    "Impossible de supprimer cet emplacement : "
                    + "des capteurs y sont encore associés.");
        }

        emplacementRepository.deleteById(id);
    }

    // Compter les emplacements
    public long countEmplacements() {
        return emplacementRepository.count();
    }
}
