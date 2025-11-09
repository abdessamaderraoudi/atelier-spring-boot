package com.fstt.atelier.controller;

import com.fstt.atelier.dto.StationDto;
import com.fstt.atelier.service.StationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations") // CRUD Station
@CrossOrigin(origins = "http://localhost:4200")
public class StationController {

    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    // CREATE (POST /api/stations)
    @PostMapping
    public ResponseEntity<StationDto> createStation(@RequestBody StationDto stationDto) {
        StationDto savedStation = stationService.saveStation(stationDto);
        return new ResponseEntity<>(savedStation, HttpStatus.CREATED); // HTTP 201
    }

    // READ ALL (GET /api/stations)
    @GetMapping
    public List<StationDto> getAllStations() {
        return stationService.findAllStations();
    }

    // READ ONE (GET /api/stations/{id})
    @GetMapping("/{id}")
    public ResponseEntity<StationDto> getStationById(@PathVariable Long id) {
        return stationService.findStationById(id)
                .map(ResponseEntity::ok) // HTTP 200
                .orElseGet(() -> ResponseEntity.notFound().build()); // HTTP 404
    }

    // UPDATE (PUT /api/stations/{id})
    @PutMapping("/{id}")
    public ResponseEntity<StationDto> updateStation(@PathVariable Long id, @RequestBody StationDto stationDto) {
        return stationService.updateStation(id, stationDto)
                .map(ResponseEntity::ok) // HTTP 200
                .orElseGet(() -> ResponseEntity.notFound().build()); // HTTP 404
    }

    // DELETE (DELETE /api/stations/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStation(@PathVariable Long id) {
        stationService.deleteStation(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // HTTP 204
    }
}