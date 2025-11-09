package com.fstt.atelier.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class HistoCarb {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date; // +date [cite: 25]
    private double prix; // +prix [cite: 25]

    // Relation Many-to-One vers Station
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "station_id", nullable = false)
    private Station station;

    // Relation Many-to-One vers Carburant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carburant_id", nullable = false)
    private Carburant carburant;
}
