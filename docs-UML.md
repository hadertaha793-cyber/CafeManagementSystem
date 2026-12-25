# Modélisation UML — Café Management System

## Cas d’utilisation
```mermaid
flowchart LR
    Gerant[Gérant du café] --> C1((Gérer catégories))
    Gerant --> C2((Gérer boissons))
    Gerant --> C3((Gérer commandes))
    Gerant --> C4((Gérer lignes de commande))
    Gerant --> C5((Consulter le total))
    Testeur[Développeur / testeur] --> C5
```

## Diagramme de classes
```mermaid
classDiagram
    Categorie "1" --> "0..*" Boisson : possède
    Commande "1" --> "0..*" LigneCommande : contient
    Boisson "1" --> "0..*" LigneCommande : concerne
    class Categorie { Long id; String nom; String description }
    class Boisson { Long id; String nom; String description; Double prix; Long categorie_id }
    class Commande { Long id; Int nombreClient; StatutCommande statut; LocalDateTime date }
    class LigneCommande { Long id; Int quantite; Double prixTotal; Long commande_id; Long boisson_id }
```
