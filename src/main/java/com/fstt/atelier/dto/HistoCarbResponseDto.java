package com.fstt.atelier.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class HistoCarbResponseDto {
    private Long id;
    private LocalDate date;
    private double prix;

    // Informations minimales sur la station et le carburant
    private Long stationId;
    private String stationNom;
    private Long carburantId;
    private String carburantNom;
}