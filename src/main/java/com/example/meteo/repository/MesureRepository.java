package com.example.meteo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.meteo.model.Mesure;

@Repository
public interface MesureRepository extends JpaRepository<Mesure, Long> {

    List<Mesure> findByCapteur_Id(String capteurId);

    List<Mesure> findByDateMesureBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );

    List<Mesure> findByCapteur_IdAndDateMesureBetween(
            String capteurId,
            LocalDateTime debut,
            LocalDateTime fin
    );
}