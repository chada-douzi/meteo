package com.example.meteo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Capteur {

    @NotBlank(message = "L'identifiant du capteur est obligatoire")
    @Pattern(regexp = "C\\d{2,}", message = "L'identifiant doit respecter le format C01, C02, etc.")
    private String id;

    @NotBlank(message = "Le nom du capteur est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @NotBlank(message = "Le type du capteur est obligatoire")
    @Size(max = 50, message = "Le type ne doit pas dépasser 50 caractères")
    private String type;

    private boolean actif;

    @NotNull(message = "L'emplacement du capteur est obligatoire")
    private Emplacement emplacement;

    // Constructeur vide
    public Capteur() {
    }

    // Constructeur avec paramètres
    public Capteur(String id, String nom, String type,
                   boolean actif, Emplacement emplacement) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.actif = actif;
        this.emplacement = emplacement;
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public Emplacement getEmplacement() {
        return emplacement;
    }

    public void setEmplacement(Emplacement emplacement) {
        this.emplacement = emplacement;
    }
}
