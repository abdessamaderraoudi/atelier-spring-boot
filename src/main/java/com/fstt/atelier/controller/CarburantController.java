package com.fstt.atelier.controller;

import com.fstt.atelier.dto.CarburantDto;
import com.fstt.atelier.service.CarburantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carburants") // CRUD Carburant
@CrossOrigin(origins = "http://localhost:4200")
public class CarburantController {

    private final CarburantService carburantService;

    public CarburantController(CarburantService carburantService) {
        this.carburantService = carburantService;
    }

    // CREATE (POST /api/carburants)
    @PostMapping
    public ResponseEntity<CarburantDto> createCarburant(@RequestBody CarburantDto carburantDto) {
        CarburantDto savedCarburant = carburantService.saveCarburant(carburantDto);
        return new ResponseEntity<>(savedCarburant, HttpStatus.CREATED); // HTTP 201
    }

    // READ ALL (GET /api/carburants)
    @GetMapping
    public List<CarburantDto> getAllCarburants() {
        return carburantService.findAllCarburants();
    }

    // READ ONE (GET /api/carburants/{id})
    @GetMapping("/{id}")
    public ResponseEntity<CarburantDto> getCarburantById(@PathVariable Long id) {
        return carburantService.findCarburantById(id)
                .map(ResponseEntity::ok) // HTTP 200
                .orElseGet(() -> ResponseEntity.notFound().build()); // HTTP 404
    }

    // UPDATE (PUT /api/carburants/{id})
    @PutMapping("/{id}")
    public ResponseEntity<CarburantDto> updateCarburant(@PathVariable Long id, @RequestBody CarburantDto carburantDto) {
        return carburantService.updateCarburant(id, carburantDto)
                .map(ResponseEntity::ok) // HTTP 200
                .orElseGet(() -> ResponseEntity.notFound().build()); // HTTP 404
    }

    // DELETE (DELETE /api/carburants/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarburant(@PathVariable Long id) {
        carburantService.deleteCarburant(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // HTTP 204
    }
}