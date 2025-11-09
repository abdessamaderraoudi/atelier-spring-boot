⛽ Projet de Gestion des Stations et Carburants (Atelier Spring Boot/Angular)

Table des Matières

Introduction

Architecture Technique Détaillée

Fonctionnalités Clés et Modélisation

Prérequis du Développement

Installation et Démarrage du Projet

Connexion à GitHub et Authentification Sécurisée (Rappel SSH)

1. Introduction

Ce projet a été développé dans le cadre d'un atelier d'approfondissement sur les applications distribuées et les architectures orientées services (SOA/Microservices). Son objectif principal est de fournir une solution robuste pour la gestion complète et en temps réel des données relatives aux stations-service, aux carburants qu'elles proposent, et surtout, l'évolution de leurs prix.

Il ne s'agit pas seulement d'une application CRUD basique, mais d'une démonstration de la communication asynchrone et structurée entre deux couches distinctes.

L'application est décomposée en deux parties :

Backend (Spring Boot) : Il est le cœur de la logique métier. Il expose des APIs REST sécurisées qui servent de porte d'entrée unique pour l'accès et la modification des données. Il est responsable de la validation, de la persistance et de la gestion des transactions.

Frontend (Angular) : C'est l'interface utilisateur web monopage (SPA). Son rôle est de fournir une expérience utilisateur fluide et réactive, en traduisant les interactions utilisateurs en requêtes HTTP (GET, POST, PUT, DELETE) vers le Backend.

L'interaction entre ces deux composants nécessite une configuration minutieuse, notamment en matière de sécurité inter-domaines.

2. Architecture Technique Détaillée

Le projet s'appuie sur une pile technique "full-stack" standardisée, garantissant performance et maintenabilité.

Composant

Technologie

Version Clé

Rôle Détaillé

Backend

Spring Boot

3.x (Java)

Fournit un serveur embarqué (Tomcat/Netty) et gère l'orchestration des données. Utilise Spring Data JPA pour l'accès aux données.

Persistance

MySQL / H2 (ou autre)

Dernière Stable

Base de données relationnelle. H2 est souvent utilisé en développement pour sa simplicité (base de données en mémoire), tandis que MySQL serait le choix en production.

Frontend

Angular

17+ (TypeScript)

Basé sur l'architecture par composants et les Stand-alone Components. Le routage est géré par le module natif (RouterModule).

Communication

API RESTful

HTTP

Utilisation des verbes HTTP (GET, POST, PUT, DELETE) pour manipuler les ressources.

Développement

Angular CLI

Dernière Stable

Outil essentiel pour la génération de code, la construction, l'optimisation (AOT) et le serveur de développement.

2.1. Flux de Communication (Contraintes)

La liaison entre http://localhost:4200 (Angular) et http://localhost:8080 (Spring Boot) est régie par la politique CORS (Cross-Origin Resource Sharing). Si le backend Spring Boot n'autorise pas explicitement les requêtes provenant du domaine Angular, le navigateur les bloquera pour des raisons de sécurité. Une configuration CORS adéquate est donc indispensable au démarrage du projet.

3. Fonctionnalités Clés et Modélisation

Le système est conçu autour de trois entités principales qui décrivent le domaine fonctionnel de l'application :

Stations-service (/stations) :

Objectif : Gérer les points de vente physiques.

Opérations : Permet la création d'une nouvelle station, la récupération de toutes les stations, la mise à jour de ses informations (adresse, nom, etc.), et sa suppression.

Carburants (/carburants) :

Objectif : Définir et maintenir la liste des types de carburants supportés par le système (SP98, Gazole, E85, etc.).

Opérations : CRUD classique pour ajouter de nouveaux types ou modifier les existants.

Historique des Prix (HistoCarb) (/historique) :

Objectif : C'est l'entité la plus complexe. Elle modélise une relation Plusieurs-à-Plusieurs (N:M) entre une Station et un Carburant à un instant T (la date) avec un prix associé.

Opérations : Enregistrement et consultation des prix en fonction de la station, du type de carburant et de la date. (Cette partie est actuellement en cours d'implémentation et sera l'objet des prochaines étapes de l'atelier.)

4. Prérequis du Développement

Pour garantir un environnement de travail stable et éviter les erreurs de dépendance, veuillez vous assurer d'avoir les versions logicielles suivantes :

Java Development Kit (JDK) 17 ou supérieur : Vérifiez avec java -version.

Maven (ou Gradle) : Le gestionnaire de dépendances pour Spring Boot. Vérifiez avec mvn -v.

Node.js et npm : Version LTS (Long-Term Support) recommandée. Node.js fournit l'environnement d'exécution pour Angular. Vérifiez avec node -v et npm -v.

Angular CLI (npm install -g @angular/cli) : L'interface en ligne de commande Angular pour générer, servir et construire le code.

Git : Essentiel pour le contrôle de version et la collaboration.

5. Installation et Démarrage du Projet

5.1. Cloner le Dépôt

La méthode SSH est préférée pour des raisons de sécurité et de commodité. Si vous n'avez pas configuré SSH, veuillez vous référer à la Section 6.

git clone git@github.com:abdessamaderraoudi/atelier-spring-boot.git
cd atelier-spring-boot


5.2. Démarrage du Backend (Spring Boot)

Le backend doit impérativement être démarré en premier pour que le frontend puisse faire ses appels API.

Accédez au dossier du backend (où se trouve le pom.xml):

cd backend/
<img width="1920" height="1048" alt="Capture d’écran du 2025-11-07 20-49-31" src="https://github.com/user-attachments/assets/d5742ff1-57f5-4bcc-a185-56218cebd061" />

<img width="1920" height="1048" alt="Capture d’écran du 2025-11-07 20-49-17" src="https://github.com/user-attachments/assets/e0598c3b-50f6-4c62-b9f6-0b1fea61b921" />

<img width="1920" height="1048" alt="Capture d’écran du 2025-11-07 20-47-43" src="https://github.com/user-attachments/assets/35e47c81-213d-4af3-a042-fe3f290128fc" />

<img width="1920" height="1048" alt="Capture d’écran du 2025-11-07 20-47-21" src="https://github.com/user-attachments/assets/a3398c45-977c-43ed-93b0-a58ed182c082" />




Construisez et exécutez l'application en utilisant le wrapper Maven :

./mvnw spring-boot:![Uploading Capture d’écran du 2025-11-07 20-49-31.png…]()
run


Le backend démarrera normalement sur http://localhost:8080. Vérifiez la console pour vous assurer qu'il n'y a pas d'erreurs de connexion à la base de données.

5.3. Démarrage du Frontend (Angular)

Accédez au dossier du frontend et installez les dépendances la première fois :

cd ../frontend/front/
npm install


Cette étape peut prendre quelques minutes, elle télécharge tous les modules nécessaires (node_modules).

Lancez l'application Angular en mode développement :

ng serve


L'application sera accessible dans votre navigateur à l'adresse http://localhost:4200/. Le mode ng serve active la recompilation automatique (Live Reload) pour un développement rapide.

5.4. Vérification de la Connexion et Dépannage CORS

API URL de Base : http://localhost:8080/api

Application Angular : http://localhost:4200/

Note Importante (CORS) : Si les requêtes échouent avec un message d'erreur de blocage dans la console du navigateur (Ex: "Cross-Origin Request Blocked"), assurez-vous que la configuration CORS dans votre code Spring Boot (@CrossOrigin sur les contrôleurs ou un WebMvcConfigurer global) autorise explicitement les requêtes provenant de l'origine http://localhost:4200.

6. Connexion à GitHub et Authentification Sécurisée (Rappel SSH)

Pour pouvoir pousser vos modifications (git push) vers le dépôt distant, vous devez vous authentifier de manière sécurisée.

Vérifiez le protocole de votre remote (depuis la racine du dépôt Git) :

git remote -v


Si l'URL est https://..., Git vous demandera un Personal Access Token (PAT). Configurez-le via les paramètres de GitHub.

Si l'URL est git@github.com:..., Git utilisera la clé SSH.

Configuration de la Clé SSH (Recommandée) :

Génération : Créez votre paire de clés sur votre machine Linux : (ssh-keygen -t ed25519).

Ajout à GitHub : Copiez la clé publique (cat ~/.ssh/id_ed25519.pub) et collez-la dans les Settings -> SSH and GPG keys de votre compte GitHub.

Démarrage : Assurez-vous que l'agent SSH est démarré et que la clé est chargée avant chaque push (eval "$(ssh-agent -s)" puis ssh-add).
