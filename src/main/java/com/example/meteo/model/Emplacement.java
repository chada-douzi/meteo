package com.example.meteo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Emplacement {

    private Long id;

    @NotBlank(message = "Le nom de l'emplacement est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description;

    // Constructeur vide
    public Emplacement() {
    }

    // Constructeur avec paramètres
    public Emplacement(Long id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}