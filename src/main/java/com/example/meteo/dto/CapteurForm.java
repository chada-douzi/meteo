
package com.example.meteo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CapteurForm {

    @NotBlank(message = "L'identifiant est obligatoire.")
    @Pattern(
        regexp = "C\\d{2,}",
        message = "L'identifiant doit respecter le format C01, C02, etc."
    )
    private String id;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères.")
    private String nom;

    @NotBlank(message = "Le type est obligatoire.")
    @Size(max = 50, message = "Le type ne doit pas dépasser 50 caractères.")
    private String type;

    private boolean actif = true;

    @NotNull(message = "Veuillez sélectionner un emplacement.")
    private Long emplacementId;

    public CapteurForm() {
    }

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

    public Long getEmplacementId() {
        return emplacementId;
    }

    public void setEmplacementId(Long emplacementId) {
        this.emplacementId = emplacementId;
    }
}
