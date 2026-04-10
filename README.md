# Students App — Product REST API

Application Spring Boot exposant une API REST pour la gestion de produits, avec persistance MySQL et base H2 pour les tests.

## Stack technique

- **Java 17**
- **Spring Boot 4.0.5**
- **Spring Data JPA**
- **MySQL** (base de données principale)
- **H2** (base en mémoire pour les tests)
- **Lombok**
- **Maven**

## Structure du projet

```
src/
├── main/java/ma/enset/studentsapp/
│   ├── StudentsAppApplication.java       # Point d'entrée
│   ├── entities/
│   │   └── Product.java                  # Entité JPA
│   ├── repositories/
│   │   └── ProductRepositoriy.java       # Repository JPA + requêtes custom
│   └── web/
│       └── ProductRestService.java       # Contrôleur REST
└── main/resources/
    └── application.properties            # Configuration
```

## Entité Product

| Champ      | Type   | Description          |
|------------|--------|----------------------|
| `id`       | Long   | Identifiant (auto)   |
| `name`     | String | Nom du produit       |
| `price`    | double | Prix                 |
| `quantity` | int    | Quantité en stock    |

## Endpoints REST

| Méthode | URL                          | Description                              |
|---------|------------------------------|------------------------------------------|
| GET     | `/products`                  | Liste tous les produits                  |
| GET     | `/products/{id}`             | Récupère un produit par son ID           |
| GET     | `/products/price/{price}`    | Produits dont le prix >= valeur donnée   |

## Configuration

Dans `src/main/resources/application.properties` :

```properties
server.port=8085
spring.datasource.url=jdbc:mysql://localhost:3306/products_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root1234
spring.jpa.hibernate.ddl-auto=update
```

> Modifie `username` et `password` selon ta configuration MySQL locale.

## Lancer le projet

### Prérequis

- Java 17+
- MySQL en cours d'exécution

### Démarrage

```bash
./mvnw spring-boot:run
```

L'API sera disponible sur `http://localhost:8085`.

## Requêtes JPA custom

Le repository expose plusieurs méthodes de recherche :

```java
// Par nom (contient)
List<Product> findByNameContains(String mc);

// Recherche JPQL avec LIKE
List<Product> search(String x);

// Par prix minimum
List<Product> findByPriceGreaterThanEqual(double price);

// Prix supérieur à (JPQL)
List<Product> plusgrand(double price);
```
