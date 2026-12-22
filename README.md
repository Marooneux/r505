# r505

API de gestion d'équipes de sport (joueurs, rencontres, feuilles de match, statistiques), développée avec Spring Boot.

## Prérequis

- JDK 21
- MySQL 8

## Installation

1. Créer la base de données :

   ```sql
   CREATE DATABASE r505;
   ```

2. Créer un fichier `.env` à la racine du projet :

   ```properties
   BD_URL=jdbc:mysql://localhost:3306/r505
   BD_USER=utilisateur_mysql
   BD_PASS=mot_de_passe_mysql
   JWT_SECRET=une_chaine_aleatoire_de_32_caracteres_minimum
   ADMIN_USER=nom_du_premier_moderateur
   ADMIN_PASS=mot_de_passe_du_premier_moderateur
   ```

3. Lancer l'application :

   ```
   ./mvnw spring-boot:run
   ```

   Sous Windows : `.\mvnw.cmd spring-boot:run`

L'API est disponible sur http://localhost:8080. Les tables et le premier compte modérateur sont créés au premier démarrage.

## Utilisation

- `POST /auth/inscription` (`username`, `password`, `nomEquipe`) crée un compte entraîneur et son équipe.
- `POST /auth/login` (`username`, `password`) renvoie un token, à envoyer dans le header `Authorization: Bearer <token>`.
- `GET /rencontres/all` est accessible sans compte.

| Rôle | Accès |
|---|---|
| `MODERATEUR` | toutes les équipes, choisies avec le paramètre `equipeId` |
| `ENTRAINEUR` | son équipe |
| `JOUEUR` | consultation de son équipe et de ses propres statistiques |

## Structure

Dans `src/main/java/com/iut_tlse3/r505` :

- `controller` : routes de l'API
- `model` : entités JPA
- `repository` : accès à la base de données
- `security` : token JWT, rôles et accès aux équipes

## Auteur

Luka
