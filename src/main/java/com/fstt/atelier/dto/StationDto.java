package com.fstt.atelier.dto;

import lombok.Data;

@Data // Lombok pour Getters et Setters
public class StationDto {
    private Long id; // Optionnel pour la création, nécessaire pour la mise à jour
    private String nom;
    private String ville;
    private String adresse;
}