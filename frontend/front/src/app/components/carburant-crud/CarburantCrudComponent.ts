import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Carburant } from '../../models/carburant.model';
import { CarburantService } from '../../services/carburant.service';

@Component({
  selector: 'app-carburant-crud',
  standalone: true,
  imports: [CommonModule, FormsModule], // Nécessaire pour les boucles (*ngFor) et les formulaires (ngModel)
  templateUrl: './carburant-crud.component.html',
  styleUrls: ['./carburant-crud.component.css']
})
export class CarburantCrudComponent implements OnInit {

  carburants: Carburant[] = [];
  
  // Modèle pour l'ajout et la modification
  newCarburant: Partial<Carburant> = {}; 
  selectedCarburant: Carburant | null = null; 
  isEditing: boolean = false;

  constructor(private carburantService: CarburantService) { }

  ngOnInit(): void {
    this.loadCarburants();
  }

  // 1. READ (Charger tous les carburants)
  loadCarburants(): void {
    this.carburantService.findAll().subscribe(
      data => {
        this.carburants = data;
      },
      error => {
        console.error('Erreur de chargement des carburants', error);
      }
    );
  }

  // 2. CREATE (Ajouter un nouveau carburant)
  createCarburant(): void {
    this.carburantService.create(this.newCarburant).subscribe(
      () => {
        this.loadCarburants(); // Recharger la liste
        this.newCarburant = {}; // Réinitialiser le formulaire
      },
      error => {
        console.error('Erreur de création', error);
      }
    );
  }

  // Préparer le formulaire pour la modification
  editCarburant(carburant: Carburant): void {
    this.selectedCarburant = { ...carburant }; // Cloner l'objet
    this.isEditing = true;
  }

  // 3. UPDATE (Mettre à jour le carburant sélectionné)
  updateCarburant(): void {
    if (this.selectedCarburant && this.selectedCarburant.id) {
      this.carburantService.update(this.selectedCarburant).subscribe(
        () => {
          this.loadCarburants(); // Recharger la liste
          this.cancelEdit();
        },
        error => {
          console.error('Erreur de mise à jour', error);
        }
      );
    }
  }

  cancelEdit(): void {
    this.selectedCarburant = null;
    this.isEditing = false;
  }

  // 4. DELETE (Supprimer un carburant)
  deleteCarburant(id: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer ce carburant ?')) {
      this.carburantService.delete(id).subscribe(
        () => {
          this.loadCarburants(); // Recharger la liste après suppression
        },
        error => {
          console.error('Erreur de suppression', error);
        }
      );
    }
  }
}