package com.example.meteo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.meteo.model.Capteur;

@Repository
public interface CapteurRepository extends JpaRepository<Capteur, String> {

    List<Capteur> findByEmplacementId(Long emplacementId);
}