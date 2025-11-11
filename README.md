# Parking Management Modern

Application Java Swing moderne pour la gestion de parking avec une interface utilisateur élégante et responsive.

## Structure du projet

```
ParkingManagementModern/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── parkingmanagementmodern/
│                   ├── Main.java
│                   ├── model/
│                   │   ├── Parking.java
│                   │   └── Vehicle.java
│                   ├── controller/
│                   │   └── MainController.java
│                   └── view/
│                       └── MainView.java
├── pom.xml
└── README.md
```

## Caractéristiques

- **Interface moderne** : Design avec couleurs douces et agréables
- **Responsive** : Interface adaptative qui s'ajuste à différentes tailles d'écran
- **Architecture MVC** : Séparation claire entre Modèle, Vue et Contrôleur
- **Composants Swing modernisés** : Utilisation des meilleures pratiques Swing

## Prérequis

- Java 11 ou supérieur
- Maven 3.6 ou supérieur (optionnel)

## Compilation et exécution

### Avec Maven

```bash
# Compiler le projet
mvn clean compile

# Exécuter l'application
mvn exec:java -Dexec.mainClass="com.parkingmanagementmodern.Main"

# Créer un JAR exécutable
mvn clean package
java -jar target/ParkingManagementModern-1.0.0.jar
```

### Sans Maven (compilation manuelle)

```bash
# Compiler
javac -d out src/main/java/com/parkingmanagementmodern/**/*.java

# Exécuter
java -cp out com.parkingmanagementmodern.Main
```

## Packages

- **model** : Contient les classes de données (Parking, Vehicle)
- **controller** : Contient la logique métier et la coordination (MainController)
- **view** : Contient les interfaces utilisateur (MainView)

## Couleurs de l'interface

- **Couleur primaire** : Bleu doux (#6495ED)
- **Couleur secondaire** : Rose doux (#FFB6C1)
- **Fond** : Gris très clair (#F5F5FA)
- **Cartes** : Blanc avec accents colorés

## Développement futur

- Gestion complète des véhicules (ajout, modification, suppression)
- Gestion des places de parking
- Système de facturation
- Statistiques et rapports
- Export de données

## Auteur

Développé avec Java Swing et une architecture MVC moderne.

