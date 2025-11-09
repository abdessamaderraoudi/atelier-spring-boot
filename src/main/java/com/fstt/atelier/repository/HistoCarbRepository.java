package com.fstt.atelier.repository;

import com.fstt.atelier.entity.HistoCarb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité HistoCarb.
 * Contient des méthodes personnalisées pour la gestion des prix journaliers.
 */
@Repository
public interface HistoCarbRepository extends JpaRepository<HistoCarb, Long> {

    /**
     * Recherche un enregistrement de prix spécifique pour une station, un carburant et une date donnée.
     * C'est crucial pour la "gestion des prix journaliers" afin de mettre à jour le prix existant ou d'en créer un nouveau.
     */
    Optional<HistoCarb> findByStationIdAndCarburantIdAndDate(Long stationId, Long carburantId, LocalDate date);

    /**
     * Récupère tout l'historique des prix pour une Station.
     * Les résultats sont triés par date décroissante pour montrer les prix les plus récents en premier.
     */
    List<HistoCarb> findByStationIdOrderByDateDesc(Long stationId);

    // Vous pouvez ajouter d'autres méthodes si nécessaire, par exemple :
    // List<HistoCarb> findByCarburantIdAndDateBetween(Long carburantId, LocalDate startDate, LocalDate endDate);
}