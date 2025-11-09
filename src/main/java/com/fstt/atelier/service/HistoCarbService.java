package com.fstt.atelier.service;

import com.fstt.atelier.dto.HistoCarbResponseDto;
import com.fstt.atelier.entity.Carburant;
import com.fstt.atelier.entity.HistoCarb;
import com.fstt.atelier.entity.Station;
import com.fstt.atelier.repository.CarburantRepository;
import com.fstt.atelier.repository.HistoCarbRepository;
import com.fstt.atelier.repository.StationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HistoCarbService {

    private final HistoCarbRepository histoCarbRepository;
    private final StationRepository stationRepository;
    private final CarburantRepository carburantRepository;

    public HistoCarbService(HistoCarbRepository histoCarbRepository,
                            StationRepository stationRepository,
                            CarburantRepository carburantRepository) {
        this.histoCarbRepository = histoCarbRepository;
        this.stationRepository = stationRepository;
        this.carburantRepository = carburantRepository;
    }

    // --- MAPPER ---
    private HistoCarbResponseDto toDto(HistoCarb entity) {
        HistoCarbResponseDto dto = new HistoCarbResponseDto();
        dto.setId(entity.getId());
        dto.setDate(entity.getDate());
        dto.setPrix(entity.getPrix());

        // Mapping des infos des entités liées (attention au FetchType.LAZY dans un vrai projet)
        dto.setStationId(entity.getStation().getId());
        dto.setStationNom(entity.getStation().getNom());
        dto.setCarburantId(entity.getCarburant().getId());
        dto.setCarburantNom(entity.getCarburant().getNom());
        return dto;
    }
    // --- FIN MAPPER ---

    /**
     * Implémentation de la gestion des prix journaliers du carburant d'une station donnée.
     */
    @Transactional
    public HistoCarbResponseDto saveOrUpdateDailyPrice(Long stationId, Long carburantId, double prix) {
        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station non trouvée: " + stationId));

        Carburant carburant = carburantRepository.findById(carburantId)
                .orElseThrow(() -> new RuntimeException("Carburant non trouvé: " + carburantId));

        LocalDate today = LocalDate.now();

        // Cherche s'il existe déjà un prix pour cette station, ce carburant et cette date
        Optional<HistoCarb> existingHistoCarb = histoCarbRepository
                .findByStationIdAndCarburantIdAndDate(stationId, carburantId, today);

        HistoCarb histoCarb;
        if (existingHistoCarb.isPresent()) {
            histoCarb = existingHistoCarb.get();
        } else {
            histoCarb = new HistoCarb();
            histoCarb.setStation(station);
            histoCarb.setCarburant(carburant);
            histoCarb.setDate(today);
        }

        histoCarb.setPrix(prix);
        HistoCarb savedHistoCarb = histoCarbRepository.save(histoCarb);

        return toDto(savedHistoCarb);
    }

    // Lire l'historique par station
    public List<HistoCarbResponseDto> findHistoryByStation(Long stationId) {
        return histoCarbRepository.findByStationIdOrderByDateDesc(stationId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}