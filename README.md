# Café Management System

Projet individuel réalisé par **Taha Hader**.  
C'est une API REST (Spring Boot / Kotlin) pour gérer un café : catégories, boissons, commandes et lignes de commande.

## Ce qui a été fait
- Définition du modèle et des entités JPA avec leurs relations
- Mise en place du projet Spring Boot (Kotlin + Gradle)
- Configuration de la base de données H2 en mode fichier
- Création des repositories (`JpaRepository`), des services CRUD et des contrôleurs REST
- Calcul automatique du prix total des lignes de commande et des commandes

## Lancer le projet
1. Ouvrir le dossier `CafeManagementSystem` dans **Android Studio** (File > Open).
2. Sélectionner le JDK intégré (version 17+) et laisser Gradle se synchroniser.
3. Lancer `CafeManagementApplication.kt` (ou exécuter `./gradlew bootRun` / `gradlew.bat bootRun` depuis le terminal).

Une fois démarrée, l'API est accessible sur `http://localhost:8080`.

## Base de données (H2)
La console H2 est disponible sur `http://localhost:8080/h2-console` :
- **JDBC URL :** `jdbc:h2:file:./data/cafedb`
- **User :** `sa`
- **Password :** *(vide)*

## Structure des données
- **Categorie** 1 — N **Boisson**
- **Commande** 1 — N **LigneCommande**
- **Boisson** 1 — N **LigneCommande**

Notes rapides :
- `prixTotal` sur une ligne de commande est calculé automatiquement (`quantité * prix de la boisson`).
- `nombreClient` est géré comme un entier supérieur à 0, conformément à l'énoncé.

## Endpoints principaux
- **CRUD complet :**
  - `/api/categories`
  - `/api/boissons`
  - `/api/commandes`
  - `/api/lignes-commandes`
- **Filtres et calculs :**
  - `GET /api/categories/{id}/boissons`
  - `GET /api/commandes/{id}/lignes`
  - `GET /api/commandes/{id}/total`

## Tester avec Postman
La collection se trouve dans `postman/CafeManagementSystem.postman_collection.json`.  
Il suffit de l'importer, vérifier que `baseUrl` pointe bien vers `http://localhos
