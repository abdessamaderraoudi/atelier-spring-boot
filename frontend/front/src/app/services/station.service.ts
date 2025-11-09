import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment'; 
import { Station } from '../models/station.model';

@Injectable({
  providedIn: 'root' 
})
export class StationService {
  
  // L'URL de base sera: http://localhost:8080/api/stations
  private apiUrl = `${environment.backendUrl}/stations`;

  constructor(private http: HttpClient) { }

  // 1. READ ALL (GET /api/stations)
  /**
   * Récupère la liste complète des stations.
   */
  findAll(): Observable<Station[]> {
    return this.http.get<Station[]>(this.apiUrl);
  }

  // 2. READ ONE (GET /api/stations/{id})
  /**
   * Récupère une station par son ID.
   */
  findById(id: number): Observable<Station> {
    return this.http.get<Station>(`${this.apiUrl}/${id}`);
  }

  // 3. CREATE (POST /api/stations)
  /**
   * Crée une nouvelle station.
   */
  create(station: Partial<Station>): Observable<Station> {
    // Les champs envoyés correspondent au StationDto attendu par Spring
    const payload = { nom: station.nom, ville: station.ville, adresse: station.adresse };
    return this.http.post<Station>(this.apiUrl, payload);
  }

  // 4. UPDATE (PUT /api/stations/{id})
  /**
   * Met à jour une station existante.
   */
  update(station: Station): Observable<Station> {
    return this.http.put<Station>(`${this.apiUrl}/${station.id}`, station);
  }

  // 5. DELETE (DELETE /api/stations/{id})
  /**
   * Supprime une station par son ID.
   */
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}