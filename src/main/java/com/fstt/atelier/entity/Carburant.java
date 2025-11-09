package com.fstt.atelier.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Carburant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom; // +nom [cite: 27]
    private String description; // +description [cite: 27]

    // Relation One-to-Many avec HistoCarb
    @OneToMany(mappedBy = "carburant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HistoCarb> historiquePrix;
}
