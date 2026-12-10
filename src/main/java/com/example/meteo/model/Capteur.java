package com.example.meteo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "capteurs")
public class Capteur {

    @Id
    @NotBlank(message = "L'identifiant du capteur est obligatoire")
    @Pattern(regexp = "C\\d{2,}", message = "L'identifiant doit respecter le format C01")
    @Column(length = 20, nullable = false)
    private String id;

    @NotBlank(message = "Le nom du capteur est obligatoire")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nom;

    @NotBlank(message = "Le type du capteur est obligatoire")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String type;

    @Column(nullable = false)
    private boolean actif;

    @NotNull(message = "L'emplacement est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emplacement_id", nullable = false)
    private Emplacement emplacement;

    public Capteur() {
    }

    public Capteur(String id, String nom, String type, boolean actif, Emplacement emplacement) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.actif = actif;
        this.emplacement = emplacement;
    }

    // Getters et setters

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