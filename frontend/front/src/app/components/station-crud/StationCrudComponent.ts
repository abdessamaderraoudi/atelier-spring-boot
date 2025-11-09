import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Station } from '../../models/station.model';
import { StationService } from '../../services/station.service';

@Component({
  selector: 'app-station-crud',
  standalone: true,
  imports: [CommonModule, FormsModule],
  // Utilisation des noms de fichiers courts (.html, .css)
  templateUrl: './station-crud.html', 
  styleUrls: ['./station-crud.css']
})
export class StationCrudComponent implements OnInit {

  stations: Station[] = [];
  
  // Modèle pour l'ajout
  newStation: Partial<Station> = { nom: '', ville: '', adresse: '' };
  
  // Modèle pour l'édition
  selectedStation: Station | null = null; 
  isEditing: boolean = false;

  constructor(private stationService: StationService) { }

  ngOnInit(): void {
    this.loadStations();
  }

  // READ : Charger toutes les stations
  loadStations(): void {
    this.stationService.findAll().subscribe({
      next: (data) => {
        this.stations = data;
      },
      error: (err) => {
        console.error('Erreur de chargement des stations. Vérifiez le backend et le CORS.', err);
      }
    });
  }

  // CREATE : Ajouter une nouvelle station
  createStation(): void {
    this.stationService.create(this.newStation).subscribe({
      next: () => {
        this.loadStations(); 
        this.newStation = { nom: '', ville: '', adresse: '' }; 
      },
      error: (err) => {
        console.error('Erreur de création', err);
      }
    });
  }

  // Préparer l'édition
  editStation(station: Station): void {
    this.selectedStation = { ...station }; 
    this.isEditing = true;
  }

  // UPDATE : Mettre à jour la station sélectionnée
  updateStation(): void {
    if (this.selectedStation && this.selectedStation.id) {
      this.stationService.update(this.selectedStation).subscribe({
        next: () => {
          this.loadStations(); 
          this.cancelEdit();
        },
        error: (err) => {
          console.error('Erreur de mise à jour', err);
        }
      });
    }
  }

  cancelEdit(): void {
    this.selectedStation = null;
    this.isEditing = false;
  }

  // DELETE : Supprimer une station
  deleteStation(id: number): void {
    // Remplacement de window.confirm() par une modale personnalisée si possible
    // Pour cet environnement, on conserve la fenêtre de confirmation simple
    if (confirm('Êtes-vous sûr de vouloir supprimer cette station ?')) {
      this.stationService.delete(id).subscribe({
        next: () => {
          this.loadStations(); 
        },
        error: (err) => {
          console.error('Erreur de suppression', err);
        }
      });
    }
  }
}