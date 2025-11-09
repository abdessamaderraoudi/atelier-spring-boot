package com.fstt.atelier.service;

import com.fstt.atelier.dto.StationDto;
import com.fstt.atelier.entity.Station;
import com.fstt.atelier.repository.StationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StationService {

    private final StationRepository stationRepository;

    public StationService(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    // --- MAPPERS ---
    private StationDto toDto(Station entity) {
        StationDto dto = new StationDto();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setVille(entity.getVille());
        dto.setAdresse(entity.getAdresse());
        return dto;
    }

    private Station toEntity(StationDto dto) {
        Station entity = new Station();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        }
        entity.setNom(dto.getNom());
        entity.setVille(dto.getVille());
        entity.setAdresse(dto.getAdresse());
        return entity;
    }
    // --- FIN MAPPERS ---


    // CREATE
    public StationDto saveStation(StationDto stationDto) {
        Station station = toEntity(stationDto);
        Station savedStation = stationRepository.save(station);
        return toDto(savedStation);
    }

    // READ ALL
    public List<StationDto> findAllStations() {
        return stationRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // READ ONE
    public Optional<StationDto> findStationById(Long id) {
        return stationRepository.findById(id).map(this::toDto);
    }

    // UPDATE
    public Optional<StationDto> updateStation(Long id, StationDto stationDto) {
        return stationRepository.findById(id).map(existingStation -> {
            existingStation.setNom(stationDto.getNom());
            existingStation.setVille(stationDto.getVille());
            existingStation.setAdresse(stationDto.getAdresse());
            return toDto(stationRepository.save(existingStation));
        });
    }

    // DELETE
    public void deleteStation(Long id) {
        stationRepository.deleteById(id);
    }
}