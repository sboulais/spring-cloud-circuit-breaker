# Spring Cloud Circuit Breaker - Bookstore Example

Ce projet illustre l'implémentation du pattern **Circuit Breaker** en utilisant **Spring Cloud Circuit Breaker** avec **Resilience4j** dans un environnement réactif (**Project Reactor / WebFlux**).

## Description du projet

L'application simule une librairie en ligne qui propose un service de recommandation de livres. Elle est composée de deux rôles (gérés via des profils Spring) :
1.  **Le Serveur de Recommandation** (Profil `server`) : Un service qui fournit des titres de livres de manière aléatoire sur le port `8090`.
2.  **Le Client Bookstore** (Profil `client`) : Un service qui consomme les recommandations sur le port `8080` et utilise un **Circuit Breaker** pour se protéger des pannes ou des lenteurs du serveur.

## Technologies utilisées

*   **Java 17**
*   **Spring Boot 4.x**
*   **Spring Cloud 2025.x**
*   **Spring WebFlux** (Programmation réactive)
*   **Resilience4j** (Implémentation du Circuit Breaker)
*   **WireMock** (Pour les tests d'intégration)
*   **Maven**

## Architecture & Fonctionnement

### Circuit Breaker
Le `BookService` utilise un `ReactiveCircuitBreaker` pour envelopper l'appel HTTP au service de recommandation.
*   **Timeout** : Configuré à **3 secondes** dans `application-client.properties`.
*   **Fallback** : Si le service distant répond avec une erreur ou met plus de 3 secondes à répondre, une réponse par défaut est retournée sans faire planter l'application.

### Endpoints principaux
*   `GET /recommandations` : Endpoint du serveur retournant un livre aléatoire.
*   `GET /trouverUnLivreALire` : Endpoint du client qui appelle le service de recommandation avec protection.

## Installation et Utilisation

### Prérequis
*   JDK 17+
*   Maven

### Lancement du projet

Vous pouvez simuler l'écosystème en lançant l'application avec les deux profils différents :

1.  **Démarrer le Serveur** :
    ```powershell
    ./mvnw spring-boot:run -Dspring-boot.run.profiles=server
    ```

2.  **Démarrer le Client** :
    ```powershell
    ./mvnw spring-boot:run -Dspring-boot.run.profiles=client
    ```

Testez le client via : `http://localhost:8080/trouverUnLivreALire`

## Tests

Le projet inclut des tests d'intégration automatisés utilisant **WireMock**. Ces tests valident :
*   Le comportement en cas d'erreur serveur (HTTP 500).
*   Le déclenchement du timeout si le serveur est trop lent.

Lancer les tests avec Maven :
```powershell
./mvnw test
```
