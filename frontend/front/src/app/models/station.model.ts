/**
 * Représente l'objet StationDto de votre API Spring Boot.
 */
export interface Station {
  id: number; // Correspond à Long dans Java
  nom: string;
  ville: string;
  adresse: string;
  // Ajoutez d'autres propriétés si votre DTO en contient
}