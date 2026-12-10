
package com.example.meteo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mesures")
public class Mesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String capteurId;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private Double humidite;

    @Column(nullable = false)
    private LocalDateTime dateMesure;

    public Mesure() {
    }

    public Mesure(String capteurId, Double temperature,
                  Double humidite, LocalDateTime dateMesure) {
        this.capteurId = capteurId;
        this.temperature = temperature;
        this.humidite = humidite;
        this.dateMesure = dateMesure;
    }

    public Long getId() {
        return id;
    }

    public String getCapteurId() {
        return capteurId;
    }

    public void setCapteurId(String capteurId) {
        this.capteurId = capteurId;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidite() {
        return humidite;
    }

    public void setHumidite(Double humidite) {
        this.humidite = humidite;
    }

    public LocalDateTime getDateMesure() {
        return dateMesure;
    }

    public void setDateMesure(LocalDateTime dateMesure) {
        this.dateMesure = dateMesure;
    }
}
