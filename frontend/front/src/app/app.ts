import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet], // Manque RouterLink, CommonModule, HttpClientModule
  templateUrl: './app.html', // Ce fichier n'existe pas dans le contexte unique
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('front');
}