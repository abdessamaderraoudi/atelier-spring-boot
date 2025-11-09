package com.fstt.atelier.controller;

import com.fstt.atelier.dto.HistoCarbResponseDto;
import com.fstt.atelier.service.HistoCarbService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historique") // Gestion des prix
@CrossOrigin(origins = "http://localhost:4200")
public class HistoCarbController {

    private final HistoCarbService histoCarbService;

    public HistoCarbController(HistoCarbService histoCarbService) {
        this.histoCarbService = histoCarbService;
    }

    /**
     * Met à jour/ajoute le prix journalier.
     * URL exemple: PUT /api/historique/station/1/carburant/2
     * Body JSON: { "prix": 1.55 }
     */
    @PutMapping("/station/{stationId}/carburant/{carburantId}")
    public ResponseEntity<HistoCarbResponseDto> updateDailyPrice(
            @PathVariable Long stationId,
            @PathVariable Long carburantId,
            @RequestBody HistoCarbResponseDto requestDto) {
        try {
            HistoCarbResponseDto updatedEntry = histoCarbService.saveOrUpdateDailyPrice(stationId, carburantId, requestDto.getPrix());
            return ResponseEntity.ok(updatedEntry); // HTTP 200
        } catch (RuntimeException e) {
            // Renvoie un 404 si la Station ou le Carburant n'existe pas
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // HTTP 404
        }
    }

    // Lire l'historique des prix pour une Station (GET /api/historique/station/{stationId})
    @GetMapping("/station/{stationId}")
    public List<HistoCarbResponseDto> getHistoryByStation(@PathVariable Long stationId) {
        // Renvoie une liste vide ou l'historique trouvé.
        return histoCarbService.findHistoryByStation(stationId);
    }
}