-- Création de la base de données
CREATE DATABASE IF NOT EXISTS comptes_db;

-- Sélection de la base de données
\c comptes_db;

-- Création de la table des comptes
CREATE TABLE IF NOT EXISTS comptes (
    id SERIAL PRIMARY KEY,
    proprietaire VARCHAR(100) NOT NULL,
    solde DECIMAL(10, 2) NOT NULL CHECK (solde >= 0)
);

-- Création de la table des comptes d'épargne
CREATE TABLE IF NOT EXISTS comptes_epargne (
    id SERIAL PRIMARY KEY,
    compte_id INTEGER NOT NULL,
    taux_interet DECIMAL(5, 2) NOT NULL,
    FOREIGN KEY (compte_id) REFERENCES comptes(id) ON DELETE CASCADE
);

-- Insertion des données de test
INSERT INTO comptes (proprietaire, solde) VALUES
('Jean Dupont', 1000.00),
('Marie Martin', 2000.00),
('Pierre Bernard', 1500.00);

INSERT INTO comptes_epargne (compte_id, taux_interet) VALUES
(2, 3.5),
(3, 4.0);
