package com.fstt.atelier.service;

import com.fstt.atelier.dto.CarburantDto;
import com.fstt.atelier.entity.Carburant;
import com.fstt.atelier.repository.CarburantRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CarburantService {

    private final CarburantRepository carburantRepository;

    public CarburantService(CarburantRepository carburantRepository) {
        this.carburantRepository = carburantRepository;
    }

    // --- MAPPERS ---
    private CarburantDto toDto(Carburant entity) {
        CarburantDto dto = new CarburantDto();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setDescription(entity.getDescription());
        return dto;
    }

    private Carburant toEntity(CarburantDto dto) {
        Carburant entity = new Carburant();
        if (dto.getId() != null) {
            entity.setId(dto.getId());
        }
        entity.setNom(dto.getNom());
        entity.setDescription(dto.getDescription());
        return entity;
    }
    // --- FIN MAPPERS ---

    // CREATE
    public CarburantDto saveCarburant(CarburantDto carburantDto) {
        Carburant carburant = toEntity(carburantDto);
        Carburant savedCarburant = carburantRepository.save(carburant);
        return toDto(savedCarburant);
    }

    // READ ALL
    public List<CarburantDto> findAllCarburants() {
        return carburantRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // READ ONE
    public Optional<CarburantDto> findCarburantById(Long id) {
        return carburantRepository.findById(id).map(this::toDto);
    }

    // UPDATE
    public Optional<CarburantDto> updateCarburant(Long id, CarburantDto carburantDto) {
        return carburantRepository.findById(id).map(existingCarburant -> {
            existingCarburant.setNom(carburantDto.getNom());
            existingCarburant.setDescription(carburantDto.getDescription());
            return toDto(carburantRepository.save(existingCarburant));
        });
    }

    // DELETE
    public void deleteCarburant(Long id) {
        carburantRepository.deleteById(id);
    }
}