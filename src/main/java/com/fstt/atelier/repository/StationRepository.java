package com.fstt.atelier.repository;

import com.fstt.atelier.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'entité Station.
 * Fournit automatiquement les opérations CRUD de base.
 */
@Repository
public interface StationRepository extends JpaRepository<Station, Long> {
    // Aucune méthode spécifique nécessaire pour le CRUD de base, JpaRepository le gère.
}