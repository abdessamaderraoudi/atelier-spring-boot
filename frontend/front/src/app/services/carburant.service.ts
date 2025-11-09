import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Carburant } from '../models/carburant.model';

@Injectable({
  providedIn: 'root'
})
export class CarburantService {
  
  private apiUrl = `${environment.backendUrl}/carburants`;

  constructor(private http: HttpClient) { }

  // READ ALL (GET)
  findAll(): Observable<Carburant[]> {
    return this.http.get<Carburant[]>(this.apiUrl);
  }

  // CREATE (POST)
  create(carburant: Partial<Carburant>): Observable<Carburant> {
    // Ne pas inclure l'ID pour la création
    const payload = { nom: carburant.nom, description: carburant.description };
    return this.http.post<Carburant>(this.apiUrl, payload);
  }

  // UPDATE (PUT)
  update(carburant: Carburant): Observable<Carburant> {
    return this.http.put<Carburant>(`${this.apiUrl}/${carburant.id}`, carburant);
  }

  // DELETE (DELETE)
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}