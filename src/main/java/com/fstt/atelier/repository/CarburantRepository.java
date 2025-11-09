package com.fstt.atelier.repository;

import com.fstt.atelier.entity.Carburant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'entité Carburant.
 * Fournit automatiquement les opérations CRUD de base.
 */
@Repository
public interface CarburantRepository extends JpaRepository<Carburant, Long> {
    // Aucune méthode spécifique nécessaire pour le CRUD de base.
}