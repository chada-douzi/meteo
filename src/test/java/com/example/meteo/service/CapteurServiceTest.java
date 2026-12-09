
package com.example.meteo.service;

import com.example.meteo.model.Capteur;
import com.example.meteo.model.Emplacement;
import com.example.meteo.repository.CapteurRepository;
import com.example.meteo.repository.EmplacementRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CapteurServiceTest {

    @Mock
    private CapteurRepository capteurRepository;

    @Mock
    private EmplacementRepository emplacementRepository;

    @InjectMocks
    private CapteurService capteurService;

    private Emplacement emplacement;
    private Capteur capteur;

    @BeforeEach
    void setUp() {
        emplacement = new Emplacement(
                1L, "Toit", "Toit de la station météo");

        capteur = new Capteur(
                "C01", "Temperature", "DHT11",
                true, emplacement);
    }

    // Test de récupération de tous les capteurs
    @Test
    void getAllCapteurs_Success() {

        when(capteurRepository.findAll())
                .thenReturn(List.of(capteur));

        List<Capteur> resultat =
                capteurService.getAllCapteurs();

        assertEquals(1, resultat.size());
        assertEquals("C01", resultat.get(0).getId());

        verify(capteurRepository).findAll();
    }

    // Test de recherche d'un capteur existant
    @Test
    void getCapteurById_Success() {

        when(capteurRepository.findById("C01"))
                .thenReturn(Optional.of(capteur));

        Capteur resultat =
                capteurService.getCapteurById("C01");

        assertNotNull(resultat);
        assertEquals("C01", resultat.getId());

        verify(capteurRepository).findById("C01");
    }

    // Test de recherche d'un capteur inexistant
    @Test
    void getCapteurById_NotFound() {

        when(capteurRepository.findById("C99"))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.getCapteurById("C99"));
    }

    // Test d'ajout d'un capteur
    @Test
    void addCapteur_Success() {

        when(capteurRepository.existsById("C01"))
                .thenReturn(false);

        when(emplacementRepository.existsById(1L))
                .thenReturn(true);

        when(capteurRepository.save(capteur))
                .thenReturn(capteur);

        Capteur resultat =
                capteurService.addCapteur(capteur);

        assertNotNull(resultat);
        assertEquals("C01", resultat.getId());

        verify(capteurRepository).save(capteur);
    }

    // Test d'ajout d'un capteur null
    @Test
    void addCapteur_Null() {

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.addCapteur(null));

        verifyNoInteractions(
                capteurRepository, emplacementRepository);
    }

    // Test de refus d'un identifiant déjà existant
    @Test
    void addCapteur_DuplicateId() {

        when(capteurRepository.existsById("C01"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.addCapteur(capteur));

        verify(capteurRepository, never()).save(any());
    }

    // Test de refus d'un emplacement inexistant
    @Test
    void addCapteur_InvalidEmplacement() {

        when(capteurRepository.existsById("C01"))
                .thenReturn(false);

        when(emplacementRepository.existsById(1L))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.addCapteur(capteur));

        verify(capteurRepository, never()).save(any());
    }

    // Test de refus d'un emplacement null
    @Test
    void addCapteur_NullEmplacement() {

        capteur.setEmplacement(null);

        when(capteurRepository.existsById("C01"))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.addCapteur(capteur));

        verify(capteurRepository, never()).save(any());
    }

    // Test de modification d'un capteur
    @Test
    void updateCapteur_Success() {

        Capteur nouveauCapteur = new Capteur(
                "C99", "Humidite", "DHT22",
                false, emplacement);

        when(capteurRepository.findById("C01"))
                .thenReturn(Optional.of(capteur));

        when(emplacementRepository.existsById(1L))
                .thenReturn(true);

        when(capteurRepository.save(nouveauCapteur))
                .thenReturn(nouveauCapteur);

        Capteur resultat =
                capteurService.updateCapteur(
                        "C01", nouveauCapteur);

        assertEquals("C01", resultat.getId());
        assertEquals("Humidite", resultat.getNom());

        verify(capteurRepository).save(nouveauCapteur);
    }

    // Test de modification d'un capteur inexistant
    @Test
    void updateCapteur_NotFound() {

        when(capteurRepository.findById("C99"))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.updateCapteur(
                        "C99", capteur));

        verify(capteurRepository, never()).save(any());
    }

    // Test de modification avec un capteur null
    @Test
    void updateCapteur_Null() {

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.updateCapteur(
                        "C01", null));
    }

    // Test de suppression d'un capteur
    @Test
    void deleteCapteur_Success() {

        when(capteurRepository.existsById("C01"))
                .thenReturn(true);

        assertDoesNotThrow(
                () -> capteurService.deleteCapteur("C01"));

        verify(capteurRepository).deleteById("C01");
    }

    // Test de suppression d'un capteur inexistant
    @Test
    void deleteCapteur_NotFound() {

        when(capteurRepository.existsById("C99"))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.deleteCapteur("C99"));

        verify(capteurRepository, never()).deleteById(any());
    }

    // Test de recherche des capteurs par emplacement
    @Test
    void getCapteursByEmplacement_Success() {

        when(emplacementRepository.existsById(1L))
                .thenReturn(true);

        when(capteurRepository.findByEmplacementId(1L))
                .thenReturn(List.of(capteur));

        List<Capteur> resultat =
                capteurService.getCapteursByEmplacement(1L);

        assertEquals(1, resultat.size());
        assertEquals("C01", resultat.get(0).getId());

        verify(capteurRepository).findByEmplacementId(1L);
    }

    // Test de recherche par emplacement inexistant
    @Test
    void getCapteursByEmplacement_NotFound() {

        when(emplacementRepository.existsById(99L))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> capteurService.getCapteursByEmplacement(99L));

        verify(capteurRepository, never())
                .findByEmplacementId(any());
    }
}
