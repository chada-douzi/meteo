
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
class EmplacementServiceTest {

    @Mock
    private EmplacementRepository emplacementRepository;

    @Mock
    private CapteurRepository capteurRepository;

    @InjectMocks
    private EmplacementService emplacementService;

    private Emplacement emplacement;

    @BeforeEach
    void setUp() {
        emplacement = new Emplacement(
                1L, "Toit", "Toit de la station météo");
    }

    // Test de récupération de tous les emplacements
    @Test
    void getAllEmplacements_Success() {

        when(emplacementRepository.findAll())
                .thenReturn(List.of(emplacement));

        List<Emplacement> resultat =
                emplacementService.getAllEmplacements();

        assertEquals(1, resultat.size());
        assertEquals("Toit", resultat.get(0).getNom());

        verify(emplacementRepository).findAll();
    }

    // Test de recherche d'un emplacement existant
    @Test
    void getEmplacementById_Success() {

        when(emplacementRepository.findById(1L))
                .thenReturn(Optional.of(emplacement));

        Emplacement resultat =
                emplacementService.getEmplacementById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId());
        assertEquals("Toit", resultat.getNom());

        verify(emplacementRepository).findById(1L);
    }

    // Test de recherche d'un emplacement inexistant
    @Test
    void getEmplacementById_NotFound() {

        when(emplacementRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.getEmplacementById(99L));
    }

    // Test d'ajout d'un emplacement
    @Test
    void addEmplacement_Success() {

        Emplacement nouvelEmplacement =
                new Emplacement(null, "Jardin", "Zone extérieure");

        when(emplacementRepository.save(nouvelEmplacement))
                .thenReturn(new Emplacement(
                        2L, "Jardin", "Zone extérieure"));

        Emplacement resultat =
                emplacementService.addEmplacement(nouvelEmplacement);

        assertNotNull(resultat);
        assertEquals(2L, resultat.getId());
        assertEquals("Jardin", resultat.getNom());

        verify(emplacementRepository).save(nouvelEmplacement);
    }

    // Test d'ajout d'un emplacement null
    @Test
    void addEmplacement_Null() {

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.addEmplacement(null));

        verify(emplacementRepository, never()).save(any());
    }

    // Test de refus d'un emplacement ayant déjà un ID
    @Test
    void addEmplacement_AlreadyHasId() {

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.addEmplacement(emplacement));

        verify(emplacementRepository, never()).save(any());
    }

    // Test de modification d'un emplacement
    @Test
    void updateEmplacement_Success() {

        Emplacement nouvelEmplacement =
                new Emplacement(99L, "Jardin", "Zone extérieure");

        when(emplacementRepository.findById(1L))
                .thenReturn(Optional.of(emplacement));

        when(emplacementRepository.save(nouvelEmplacement))
                .thenReturn(nouvelEmplacement);

        Emplacement resultat =
                emplacementService.updateEmplacement(
                        1L, nouvelEmplacement);

        assertEquals(1L, resultat.getId());
        assertEquals("Jardin", resultat.getNom());

        verify(emplacementRepository).save(nouvelEmplacement);
    }

    // Test de modification avec un emplacement null
    @Test
    void updateEmplacement_Null() {

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.updateEmplacement(1L, null));

        verify(emplacementRepository, never()).save(any());
    }

    // Test de modification d'un emplacement inexistant
    @Test
    void updateEmplacement_NotFound() {

        Emplacement nouvelEmplacement =
                new Emplacement(null, "Jardin", "Zone extérieure");

        when(emplacementRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.updateEmplacement(
                        99L, nouvelEmplacement));

        verify(emplacementRepository, never()).save(any());
    }

    // Test de suppression d'un emplacement sans capteurs
    @Test
    void deleteEmplacement_Success() {

        when(emplacementRepository.findById(1L))
                .thenReturn(Optional.of(emplacement));

        when(capteurRepository.findByEmplacementId(1L))
                .thenReturn(List.of());

        assertDoesNotThrow(
                () -> emplacementService.deleteEmplacement(1L));

        verify(emplacementRepository).deleteById(1L);
    }

    // Test de refus de suppression si des capteurs sont associés
    @Test
    void deleteEmplacement_HasAssociatedCapteurs() {

        Capteur capteur = new Capteur(
                "C01", "Temperature", "DHT11",
                true, emplacement);

        when(emplacementRepository.findById(1L))
                .thenReturn(Optional.of(emplacement));

        when(capteurRepository.findByEmplacementId(1L))
                .thenReturn(List.of(capteur));

        assertThrows(IllegalStateException.class,
                () -> emplacementService.deleteEmplacement(1L));

        verify(emplacementRepository, never()).deleteById(any());
    }

    // Test de suppression d'un emplacement inexistant
    @Test
    void deleteEmplacement_NotFound() {

        when(emplacementRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> emplacementService.deleteEmplacement(99L));

        verifyNoInteractions(capteurRepository);
        verify(emplacementRepository, never()).deleteById(any());
    }

    // Test de comptage des emplacements
    @Test
    void countEmplacements_Success() {

        when(emplacementRepository.count()).thenReturn(3L);

        long resultat = emplacementService.countEmplacements();

        assertEquals(3L, resultat);

        verify(emplacementRepository).count();
    }
}
