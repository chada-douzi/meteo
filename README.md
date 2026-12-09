# Station Météo Connectée

**Projet Fil Rouge — Développement d'une application web avec Java 17 et Spring Boot**

## Présentation

Station Météo Connectée est une application web développée dans le cadre du Projet Fil Rouge. Elle constitue la base d'une plateforme destinée à présenter et à gérer les informations d'une station météorologique.

Le projet repose sur le framework Spring Boot et utilise Thymeleaf pour générer les pages web dynamiques. Son interface responsive offre une présentation moderne et adaptée aux différents formats d'écran.

## Technologies utilisées

- **Java 17** — Langage de programmation.
- **Spring Boot 3.5.16** — Framework de développement.
- **Spring MVC** — Gestion des requêtes HTTP et du contrôleur.
- **Maven** — Gestion des dépendances et construction du projet.
- **Thymeleaf** — Moteur de templates.
- **HTML5 / CSS3 / JavaScript** — Développement de l'interface utilisateur.
- **Bootstrap 5.3.3** — Mise en page responsive.

## Fonctionnalités réalisées

- Création et configuration du projet Spring Boot.
- Configuration de l'environnement de développement avec Java 17 et Maven.
- Développement d'une interface d'accueil responsive.
- Intégration du moteur de templates Thymeleaf.
- Affichage dynamique du nom et de la version de la station.
- Affichage de la date et de l'heure actualisées automatiquement.
- Mise en place de services Spring.
- Injection de dépendances par constructeur et par setter.
- Vérification du démarrage du contexte Spring Boot avec un test d'intégration.

## Architecture du projet

```text
meteo/
├── src/
│   ├── main/
│   │   ├── java/com/example/meteo/
│   │   │   ├── controller/
│   │   │   │   └── HomeController.java
│   │   │   ├── service/
│   │   │   │   ├── DashboardService.java
│   │   │   │   ├── StationInfo.java
│   │   │   │   └── WelcomeService.java
│   │   │   └── MeteoApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── images/
│   │       │   └── js/
│   │       ├── templates/
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
│       └── java/com/example/meteo/
│           └── MeteoApplicationTests.java
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prérequis

Avant de lancer le projet, vérifier que les éléments suivants sont installés :

- JDK 17
- Maven (facultatif si le Maven Wrapper est utilisé)
- Un environnement de développement Java (Eclipse recommandé)

## Installation et lancement

### 1. Cloner le dépôt

```bash
git clone https://github.com/chada-douzi/meteo.git
cd meteo
```

### 2. Exécuter les tests

Sous Windows PowerShell :

```powershell
.\mvnw.cmd clean test
```

### 3. Démarrer l'application

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Accéder à l'application

Ouvrir un navigateur web à l'adresse :

```text
http://localhost:8080/
```

## Tests

Les tests sont exécutés à l'aide de Maven :

```powershell
.\mvnw.cmd clean test
```

Le test d'intégration actuel vérifie le chargement correct du contexte Spring Boot.

## Évolutions prévues

Le projet pourra évoluer progressivement vers une véritable plateforme de station météorologique connectée, avec notamment :

- L'intégration de capteurs météorologiques.
- La collecte et le traitement des données météorologiques.
- L'affichage des mesures en temps réel.
- La visualisation de l'historique des données.
- L'amélioration du tableau de bord.

---

**Projet Fil Rouge — Station Météo Connectée**

Développé avec Java 17 et Spring Boot.