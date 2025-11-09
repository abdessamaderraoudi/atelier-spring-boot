import { Routes } from '@angular/router';

// 1. Importez les composants CRUD que nous avons créés
import { StationCrudComponent } from './components/station-crud/StationCrudComponent';
import { CarburantCrudComponent } from './components/carburant-crud/CarburantCrudComponent';

export const routes: Routes = [
   
    { 
        path: 'stations', 
        component: StationCrudComponent,
        title: 'CRUD Stations'
    },
    
    // Route pour la gestion des Carburants
    { 
        path: 'carburants', 
        component: CarburantCrudComponent,
        title: 'CRUD Carburants'
    },

    // Route joker : redirige vers l'accueil si l'URL ne correspond à rien
    { 
        path: '**', 
        redirectTo: '', 
        pathMatch: 'full' 
    }
];