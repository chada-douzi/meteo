
package com.example.meteo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.meteo.model.Emplacement;

@Repository
public interface EmplacementRepository
        extends JpaRepository<Emplacement, Long> {
}
