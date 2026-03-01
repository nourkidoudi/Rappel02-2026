# Projet Gestion de Comptes Bancaires

## Description
Ce projet implémente un système de gestion de comptes bancaires en Java avec une base de données PostgreSQL.

## Structure du Projet

### Classes Métier
- **Compte.java** : Classe principale représentant un compte bancaire
  - Attributs : id, proprietaire, solde
  - Méthodes : deposer(), retirer(), getters/setters, toString()

- **CompteEpargne.java** : Classe qui hérite de Compte
  - Attribut supplémentaire : tauxInteret
  - Méthodes : calculerInterets(), appliquerInterets()

- **MontantNonValideException.java** : Exception personnalisée pour les montants invalides

### Classes de Test et Accès aux Données
- **TestCompte.java** : Classe de test des fonctionnalités
- **DatabaseConnection.java** : Gestion de la connexion PostgreSQL
- **CompteDAO.java** : Data Access Object pour les opérations CRUD

## Compilation

Pour compiler tous les fichiers Java :
```bash
javac *.java
```

## Exécution des Tests

Pour exécuter les tests :
```bash
java TestCompte
```

### Résultat Attendu :
```
=== Test de la classe Compte ===
Compte{id=1, proprietaire='Jean Dupont', solde=1000.0}
Après dépôt de 500: 1500.0
Après retrait de 200: 1300.0

=== Test de la classe CompteEpargne ===
CompteEpargne{id=2, proprietaire='Marie Martin', solde=2000.0, tauxInteret=3.5%}
Intérêts calculés: 70.0
Après application des intérêts: 2070.0

=== Test des exceptions ===
Erreur: Solde insuffisant
Erreur: Le montant doit être positif
```

## Création du JAR

Pour créer un fichier JAR :
```bash
jar cvf compte.jar Compte.class CompteEpargne.class MontantNonValideException.class TestCompte.class
```

## Configuration PostgreSQL

### Prérequis
- PostgreSQL doit être installé
- Le driver JDBC PostgreSQL doit être ajouté au classpath

### Installation du Driver JDBC
Téléchargez le driver PostgreSQL depuis : https://jdbc.postgresql.org/

Ou via Maven (pom.xml) :
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.6.0</version>
</dependency>
```

### Création de la Base de Données
1. Connectez-vous à PostgreSQL :
```bash
psql -U postgres
```

2. Exécutez le script d'initialisation :
```bash
psql -U postgres -f init_db.sql
```

### Configuration de la Connexion
Modifiez les paramètres dans DatabaseConnection.java :
```java
private static final String URL = "jdbc:postgresql://localhost:5432/comptes_db";
private static final String USER = "postgres";
private static final String PASSWORD = "password";
```

## Utilisation de la Base de Données

### Récupérer tous les comptes :
```java
List<Compte> comptes = CompteDAO.getAllComptes();
```

### Récupérer un compte par ID :
```java
Compte compte = CompteDAO.getCompteById(1);
```

### Ajouter un compte :
```java
Compte nouveau = new Compte(4, "Dupont Jean", 3000.0);
CompteDAO.addCompte(nouveau);
```

### Mettre à jour un compte :
```java
compte.setSolde(2500.0);
CompteDAO.updateCompte(compte);
```

### Supprimer un compte :
```java
CompteDAO.deleteCompte(1);
```

## Gestion des Exceptions

La classe **MontantNonValideException** est levée dans les cas suivants :
- Dépôt avec montant négatif ou nul
- Retrait avec montant négatif ou nul
- Retrait avec solde insuffisant

## Exemple d'Utilisation Complet

```java
try {
    Compte compte = new Compte(1, "Jean Dupont", 1000);
    compte.deposer(500);
    compte.retirer(200);
    System.out.println(compte);
} catch (MontantNonValideException e) {
    System.err.println("Erreur: " + e.getMessage());
}
```

## Auteur
Projet de rappel Java - Février 2026
