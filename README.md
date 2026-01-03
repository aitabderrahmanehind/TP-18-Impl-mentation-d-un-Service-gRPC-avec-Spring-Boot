# TP18 - Service gRPC avec Spring Boot

## 📋 Description du Projet

Ce projet implémente un **microservice de gestion de comptes bancaires** utilisant la technologie **gRPC** (Google Remote Procedure Call) intégré avec **Spring Boot**.

Le service permet de gérer des comptes bancaires avec des opérations de création, consultation et statistiques.

## 🎯 Fonctionnalités Principales

| Méthode RPC | Description |
|-------------|-------------|
| `AllComptes` | Récupérer tous les comptes existants |
| `CompteById` | Rechercher un compte par son identifiant |
| `TotalSolde` | Obtenir les statistiques (count, sum, average) |
| `SaveCompte` | Créer un nouveau compte bancaire |

## 🛠️ Technologies Utilisées

- **Java 17** - Langage de programmation
- **Spring Boot 4.0.0** - Framework applicatif
- **gRPC** - Framework de communication RPC
- **Protocol Buffers 3** - Sérialisation des données
- **H2 Database** - Base de données en mémoire
- **Lombok** - Réduction du code boilerplate
- **Maven** - Gestionnaire de build

## 📁 Structure du Projet

```
src/main/
├── java/org/example/grpc2/
│   ├── Grpc2Application.java       # Classe principale
│   ├── controllers/                 # Implémentation gRPC
│   │   └── CompteServiceImpl.java
│   ├── entities/                    # Entités JPA
│   │   └── Compte.java
│   ├── repositories/                # Accès données
│   │   └── CompteRepository.java
│   ├── services/                    # Logique métier
│   │   └── CompteService.java
│   └── stubs/                       # Classes Protobuf générées
├── proto/
│   └── CompteService.proto          # Définition du service
└── resources/
    └── application.properties       # Configuration
```

## 🚀 Installation et Démarrage

### Prérequis
- JDK 17+
- Maven 3.8+

### Étapes

1. **Cloner le projet**
```bash
git clone [url-du-repo]
cd TP-18-grpc-spring-boot
```

2. **Compiler le projet** (génère les stubs Protobuf)
```bash
mvn clean compile
```

3. **Lancer l'application**
```bash
mvn spring-boot:run
```

### Ports par défaut
- **HTTP**: `8088`
- **gRPC**: `9090`

## 📊 Captures d'écran

### Création d'un compte (SaveCompte)
![SaveCompte](img.png)

### Liste des comptes (AllComptes)
![AllComptes](img_1.png)

### Recherche par ID (CompteById)
![CompteById](img_2.png)

### Statistiques (TotalSolde)
![TotalSolde](img_3.png)

## 📝 Exemple de requête gRPC

```protobuf
// Créer un compte
{
  "compte": {
    "solde": 15000.0,
    "dateCreation": "2026-01-03",
    "type": "COURANT"
  }
}
```

## ⚙️ Configuration

Les paramètres de l'application sont configurables dans `application.properties`:

| Propriété | Valeur par défaut | Description |
|-----------|-------------------|-------------|
| `server.port` | 8088 | Port HTTP |
| `grpc.server.port` | 9090 | Port gRPC |
| `spring.jpa.show-sql` | true | Afficher les requêtes SQL |