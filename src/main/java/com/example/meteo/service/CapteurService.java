
package com.example.meteo.service;

import com.example.meteo.model.Capteur;
import com.example.meteo.model.Emplacement;
import com.example.meteo.repository.CapteurRepository;
import com.example.meteo.repository.EmplacementRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CapteurService {

    private final CapteurRepository capteurRepository;
    private final EmplacementRepository emplacementRepository;

    // Injection par constructeur
    public CapteurService(
            CapteurRepository capteurRepository,
            EmplacementRepository emplacementRepository) {

        this.capteurRepository = capteurRepository;
        this.emplacementRepository = emplacementRepository;
    }

    // Récupérer tous les capteurs
    public List<Capteur> getAllCapteurs() {
        return capteurRepository.findAll();
    }

    // Rechercher un capteur par identifiant
    public Capteur getCapteurById(String id) {
        return capteurRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Capteur introuvable : " + id));
    }

    // Ajouter un capteur
    public Capteur addCapteur(Capteur capteur) {

        if (capteur == null) {
            throw new IllegalArgumentException(
                    "Le capteur ne peut pas être null.");
        }

        if (capteurRepository.existsById(capteur.getId())) {
            throw new IllegalArgumentException(
                    "Cet identifiant de capteur existe déjà.");
        }

        verifierEmplacement(capteur.getEmplacement());

        return capteurRepository.save(capteur);
    }

    // Modifier un capteur
    public Capteur updateCapteur(String id, Capteur capteur) {

        if (capteur == null) {
            throw new IllegalArgumentException(
                    "Le capteur ne peut pas être null.");
        }

        Capteur ancienCapteur = getCapteurById(id);

        verifierEmplacement(capteur.getEmplacement());

        capteur.setId(ancienCapteur.getId());

        return capteurRepository.save(capteur);
    }

    // Supprimer un capteur
    public void deleteCapteur(String id) {

        if (!capteurRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Impossible de supprimer : capteur introuvable.");
        }

        capteurRepository.deleteById(id);
    }

    // Récupérer les capteurs d'un emplacement
    public List<Capteur> getCapteursByEmplacement(Long emplacementId) {

        if (!emplacementRepository.existsById(emplacementId)) {
            throw new IllegalArgumentException(
                    "Emplacement introuvable.");
        }

        return capteurRepository.findByEmplacementId(emplacementId);
    }

    // Vérifier que l'emplacement existe
    private void verifierEmplacement(Emplacement emplacement) {

        if (emplacement == null || emplacement.getId() == null) {
            throw new IllegalArgumentException(
                    "Un emplacement est obligatoire.");
        }

        if (!emplacementRepository.existsById(emplacement.getId())) {
            throw new IllegalArgumentException(
                    "L'emplacement sélectionné n'existe pas.");
        }
    }
}
