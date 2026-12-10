
package com.example.meteo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.meteo.model.Mesure;
import com.example.meteo.repository.MesureRepository;

@Service
@Transactional
public class MesureService {

    private final MesureRepository mesureRepository;

    // Injection par constructeur
    public MesureService(MesureRepository mesureRepository) {
        this.mesureRepository = mesureRepository;
    }

    // Enregistrer une mesure
    public Mesure enregistrerMesure(Mesure mesure) {
        return mesureRepository.save(mesure);
    }

    // Récupérer toutes les mesures
    @Transactional(readOnly = true)
    public List<Mesure> obtenirToutesLesMesures() {
        return mesureRepository.findAll();
    }

    // Rechercher les mesures d'un capteur
    @Transactional(readOnly = true)
    public List<Mesure> rechercherParCapteur(String capteurId) {
        return mesureRepository.findByCapteurId(capteurId);
    }

    // Rechercher les mesures sur une période
    @Transactional(readOnly = true)
    public List<Mesure> rechercherParPeriode(
            LocalDateTime debut, LocalDateTime fin) {
        return mesureRepository.findByDateMesureBetween(debut, fin);
    }

    // Rechercher les mesures d'un capteur sur une période
    @Transactional(readOnly = true)
    public List<Mesure> rechercherParCapteurEtPeriode(
            String capteurId,
            LocalDateTime debut,
            LocalDateTime fin) {

        return mesureRepository.findByCapteurIdAndDateMesureBetween(
                capteurId, debut, fin);
    }
}
