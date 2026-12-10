package com.example.meteo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.meteo.model.Capteur;
import com.example.meteo.model.Mesure;
import com.example.meteo.repository.CapteurRepository;
import com.example.meteo.repository.MesureRepository;

@Service
@Transactional
public class MesureService {

    private final MesureRepository mesureRepository;
    private final CapteurRepository capteurRepository;

    public MesureService(
            MesureRepository mesureRepository,
            CapteurRepository capteurRepository) {

        this.mesureRepository = mesureRepository;
        this.capteurRepository = capteurRepository;
    }

    public Mesure enregistrerMesure(
            String capteurId,
            Double temperature,
            Double humidite,
            LocalDateTime dateMesure) {

        Capteur capteur = capteurRepository.findById(capteurId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Capteur introuvable : " + capteurId));

        Mesure mesure = new Mesure(
                capteur, temperature, humidite, dateMesure);

        return mesureRepository.save(mesure);
    }

    @Transactional(readOnly = true)
    public List<Mesure> obtenirToutesLesMesures() {
        return mesureRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Mesure> rechercherParCapteur(String capteurId) {
        return mesureRepository.findByCapteur_Id(capteurId);
    }

    @Transactional(readOnly = true)
    public List<Mesure> rechercherParPeriode(
            LocalDateTime debut, LocalDateTime fin) {

        return mesureRepository.findByDateMesureBetween(debut, fin);
    }

    @Transactional(readOnly = true)
    public List<Mesure> rechercherParCapteurEtPeriode(
            String capteurId,
            LocalDateTime debut,
            LocalDateTime fin) {

        return mesureRepository.findByCapteur_IdAndDateMesureBetween(
                capteurId, debut, fin);
    }
}