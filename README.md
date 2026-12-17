# Examen-blan-systemes-distribue

Dépôt Spring Boot contenant une application racine minimale et le microservice `customer-service` basé sur CQRS, l'event sourcing et Axon.

## Fonctionnalités

- Créer, modifier, changer l'adresse, désactiver, réactiver et supprimer un client par commandes Axon.
- Exposer les commandes REST sous `/customers` et les requêtes REST via `QueryGateway`.
- Consulter la liste des clients, un client par identifiant ou par email depuis une projection MySQL.
- Produire et consommer six événements client : création, mise à jour, adresse, désactivation, réactivation, suppression.
- Sécuriser les routes avec OAuth2/JWT et Keycloak, sauf `/actuator/health` et `/actuator/info`.
- Intégrer Eureka, Spring Cloud Config, Actuator et un `Dockerfile` multi-étapes pour `customer-service`.

## Stack technique

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC, Spring Data JPA, Bean Validation
- Axon Framework 4.13.2 et Axon Server
- Spring Cloud 2026.0.0 : Eureka Client, Config Client
- Spring Security OAuth2 Resource Server
- MySQL
- Actuator
- Lombok
- Maven et Docker

L'application racine `ExamenBlanSystemesDistribueApplication` ne contient que le démarrage Spring Boot et la dépendance Web MVC.

## Architecture

`customer-service` sépare l'écriture et la lecture. Les contrôleurs de commandes envoient les commandes à `CommandGateway`. L'agrégat `Customer` valide les règles et applique les événements. `CustomerProjection` écoute ces événements et met à jour la table MySQL `customers`. Les requêtes passent par `QueryGateway`, `CustomerQueryHandler` et `CustomerRepository`.

```mermaid
flowchart LR
    CC[CustomerCommandController] --> CG[CommandGateway]
    CG --> AGG[Customer Aggregate]
    AGG --> EV[Événements]
    EV --> PROJ[CustomerProjection]
    PROJ --> DB[(MySQL)]
    QC[CustomerQueryController] --> QG[QueryGateway]
    QG --> QH[CustomerQueryHandler]
    QH --> DB
```

## Installation et lancement

Prérequis pour `customer-service` : JDK 25, Maven, MySQL, Axon Server, Eureka, Config Server et Keycloak.

Compiler et tester le microservice :

```bash
./mvnw -f customer-service/pom.xml clean verify
```

Lancer `customer-service` :

```bash
./mvnw -f customer-service/pom.xml spring-boot:run
```

Lancer l'application racine :

```bash
./mvnw spring-boot:run
```

Construire l'image Docker :

```bash
docker build -t customer-service customer-service
docker run -p 8081:8081 customer-service
```

Variables d'environnement lues par `customer-service` : `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_DATABASE`, `MYSQL_USERNAME`, `MYSQL_PASSWORD`, `CONFIG_SERVER_URI`, `KEYCLOAK_ISSUER_URI`, `SERVER_PORT`, `EUREKA_ENABLED`, `EUREKA_SERVER`, `AXON_SERVER`, `AXON_SERVER_PORT`, `AXON_SERVER_ENABLED`.

## Auteur

Hugues Ouedraogo, élève-ingénieur ENSET Mohammedia
