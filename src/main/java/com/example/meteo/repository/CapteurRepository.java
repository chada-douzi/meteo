
package com.example.meteo.repository;

import com.example.meteo.model.Capteur;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CapteurRepository {

    private final Map<String, Capteur> capteurs =
            new LinkedHashMap<>();

    // Récupérer tous les capteurs
    public List<Capteur> findAll() {
        return new ArrayList<>(capteurs.values());
    }

    // Rechercher un capteur par ID
    public Optional<Capteur> findById(String id) {
        return Optional.ofNullable(capteurs.get(id));
    }

    // Enregistrer ou modifier un capteur
    public Capteur save(Capteur capteur) {
        capteurs.put(capteur.getId(), capteur);
        return capteur;
    }

    // Vérifier l'existence
    public boolean existsById(String id) {
        return capteurs.containsKey(id);
    }

    // Supprimer un capteur
    public boolean deleteById(String id) {
        return capteurs.remove(id) != null;
    }

    // Rechercher les capteurs d'un emplacement
    public List<Capteur> findByEmplacementId(Long emplacementId) {

        return capteurs.values()
                .stream()
                .filter(capteur ->
                        capteur.getEmplacement() != null
                        && Objects.equals(
                                capteur.getEmplacement().getId(),
                                emplacementId
                        )
                )
                .toList();
    }

    // Compter les capteurs
    public long count() {
        return capteurs.size();
    }
}
