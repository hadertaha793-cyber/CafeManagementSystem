# Café Management System

Projet individuel de Taha Hader : API REST pour gérer les catégories, les boissons, les commandes et les lignes de commande d’un café.

## Étapes réalisées
1. Thème et entités définis.
2. Projet Spring Boot Kotlin/Gradle créé.
3. Base H2 configurée en mode fichier.
4. Entités JPA et relations créées.
5. Repositories JpaRepository créés.
6. Services CRUD et calculs ajoutés.
7. Contrôleur REST ajouté.

## Ouvrir et démarrer
1. Décompresser le dossier.
2. Dans Android Studio, choisir **File > Open** et sélectionner `CafeManagementSystem`.
3. Choisir le JDK intégré à Android Studio (17 ou plus récent) et attendre la synchronisation Gradle.
4. Lancer `CafeManagementApplication.kt`, ou exécuter `gradlew.bat bootRun` dans le terminal du projet. Le wrapper Gradle est inclus.
5. L’API écoute sur `http://localhost:8080`.

## H2 Console
URL : `http://localhost:8080/h2-console`
JDBC URL : `jdbc:h2:file:./data/cafedb` ; user : `sa` ; mot de passe vide.

## Modèle
- Categorie 1—N Boisson.
- Commande 1—N LigneCommande.
- Boisson 1—N LigneCommande.
- `prixTotal` d’une ligne est calculé automatiquement : quantité × prix de la boisson.
- `nombreClient` suit le cahier des charges reçu et représente un entier supérieur à zéro.

## API
CRUD : `/api/categories`, `/api/boissons`, `/api/commandes`, `/api/lignes-commandes`.
Filtrage : `GET /api/categories/{id}/boissons`, `GET /api/commandes/{id}/lignes`.
Total : `GET /api/commandes/{id}/total`.

## Postman
Importer `postman/CafeManagementSystem.postman_collection.json`. Garder `baseUrl` à `http://localhost:8080`, puis lancer les requêtes dans l’ordre : catégorie, boisson, commande, ligne, total.

## Remarque sur le cahier des charges
Le champ `nombreClient` est implémenté comme entier, tel qu’écrit dans le cahier des charges. Si l’intention était le nom du client, remplacez-le par `nomClient: String`. Le champ `prixTotal` d’une ligne est recalculé à partir de la quantité et du prix actuel de la boisson.


