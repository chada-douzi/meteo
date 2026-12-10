
package com.example.meteo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.meteo.model.Mesure;

@Repository
public interface MesureRepository extends JpaRepository<Mesure, Long> {

    // Rechercher les mesures d'un capteur
    List<Mesure> findByCapteurId(String capteurId);

    // Rechercher les mesures sur une période
    List<Mesure> findByDateMesureBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );

    // Rechercher les mesures d'un capteur sur une période
    List<Mesure> findByCapteurIdAndDateMesureBetween(
            String capteurId,
            LocalDateTime debut,
            LocalDateTime fin
    );
}
