Café Management System

Présentation du projet

Ce projet consiste à développer une API REST pour la gestion d'un café.

L'application permet de gérer les catégories, les boissons et les commandes. Elle permet également de gérer les lignes de chaque commande.

Le projet a été réalisé avec Kotlin et Spring Boot dans le cadre d'un mini-projet.

Technologies utilisées

- Kotlin
- Spring Boot
- Spring Data JPA
- Gradle
- Base de données H2
- Postman
- IntelliJ IDEA

Organisation du projet

Le projet est organisé en plusieurs parties :

- Entity : contient les classes qui représentent les données du projet.
- Repository : permet de communiquer avec la base de données grâce à JpaRepository.
- Service : contient les traitements et les règles de gestion.
- Controller : reçoit les requêtes HTTP et retourne les réponses.

Les entités

Le projet contient quatre entités principales :

- "Categorie"
- "Boisson"
- "Commande"
- "LigneCommande"

Relations entre les entités

- Une catégorie peut contenir plusieurs boissons.
- Une commande peut contenir plusieurs lignes de commande.
- Une boisson peut apparaître dans plusieurs lignes de commande.

Fonctionnalités

L'API permet de réaliser les opérations suivantes :

- Ajouter, afficher, modifier et supprimer une catégorie.
- Ajouter, afficher, modifier et supprimer une boisson.
- Gérer les commandes.
- Gérer les lignes de commande.
- Calculer le prix total d'une ligne de commande.
- Calculer le montant total d'une commande.

Installation et lancement

1. Télécharger ou cloner le projet depuis GitHub.
2. Ouvrir le dossier du projet dans IntelliJ IDEA.
3. Attendre la synchronisation de Gradle.
4. Vérifier que le JDK 17 est configuré.
5. Lancer la classe "CafeManagementApplication.kt".

Il est également possible de lancer le projet depuis le terminal avec :

./gradlew bootRun

Sous Windows :

gradlew.bat bootRun

L'application démarre sur :

"http://localhost:8080"

Base de données

Le projet utilise H2 comme base de données.

La console H2 est accessible à l'adresse :

"http://localhost:8080/h2-console"

Informations de connexion :

- JDBC URL : "jdbc:h2:file:./data/cafedb"
- User : "sa"
- Password : laisser vide

Tester l'API avec Postman

Une collection Postman est disponible dans le dossier "postman".

Fichier :

"CafeManagementSystem.postman_collection.json"

Il suffit d'importer cette collection dans Postman pour tester les différentes requêtes de l'API.

Auteur

Taha Hader

Projet réalisé dans le cadre de la formation NTIC – Développement mobile.
