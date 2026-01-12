-- Désactive les contraintes de clé étrangère pour permettre la suppression sans erreurs
SET session_replication_role = replica;

-- Suppression des données dans les tables
DELETE FROM detail_commande;
DELETE FROM commande;
DELETE FROM production;
DELETE FROM stock_ingredient;
DELETE FROM vente;
DELETE FROM recette;
DELETE FROM produit;
DELETE FROM achat_ingredient;
DELETE FROM ingredient;
DELETE FROM etat_stock;
DELETE FROM status_commande;
DELETE FROM category;
DELETE  FROM sous_categorie;
-- Réinitialisation des séquences (compteurs) pour chaque table à 1
-- Ces séquences sont utilisées pour les colonnes de type SERIAL qui sont utilisées comme identifiants primaires

-- Réinitialisation des séquences pour les tables avec un SERIAL
SELECT pg_catalog.setval(pg_get_serial_sequence('ingredient', 'ingredient_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('category', 'categorie_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('achat_ingredient', 'achat_ingredient_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('status_commande', 'status_commande_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('etat_stock', 'etat_stock_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('produit', 'produit_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('vente', 'vente_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('stock_ingredient', 'stock_ingredient_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('production', 'production_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('commande', 'commande_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('detail_commande', 'detail_commande_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('recette', 'recette_id'), 1, false);
SELECT pg_catalog.setval(pg_get_serial_sequence('sous_categorie', 'sous_categorie_id'), 1, false);

-- Réactive les contraintes de clé étrangère
SET session_replication_role = origin;
