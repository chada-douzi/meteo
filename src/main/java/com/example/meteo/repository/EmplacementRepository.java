
package com.example.meteo.repository;

import com.example.meteo.model.Emplacement;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmplacementRepository {

    private final Map<Long, Emplacement> emplacements =
            new LinkedHashMap<>();

    private final AtomicLong sequence = new AtomicLong(1);

    // Récupérer tous les emplacements
    public List<Emplacement> findAll() {
        return new ArrayList<>(emplacements.values());
    }

    // Rechercher un emplacement par ID
    public Optional<Emplacement> findById(Long id) {
        return Optional.ofNullable(emplacements.get(id));
    }

    // Enregistrer ou modifier un emplacement
    public Emplacement save(Emplacement emplacement) {

        if (emplacement.getId() == null) {
            emplacement.setId(sequence.getAndIncrement());
        }

        emplacements.put(emplacement.getId(), emplacement);

        return emplacement;
    }

    // Vérifier l'existence
    public boolean existsById(Long id) {
        return emplacements.containsKey(id);
    }

    // Supprimer un emplacement
    public boolean deleteById(Long id) {
        return emplacements.remove(id) != null;
    }

    // Compter les emplacements
    public long count() {
        return emplacements.size();
    }
}
