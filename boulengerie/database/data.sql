INSERT INTO ingredient (nom, unite_mesure)
VALUES ('Farine', 'kg'),
       ('Levure', 'g'),
       ('Sucre', 'g'),
       ('Sel', 'g'),
       ('Beurre', 'g'),
       ('Lait', 'L'),
       ('Oeuf', 'unité'),
       ('Chocolat', 'g'),
       ('Crème', 'L'),
       ('Miel', 'g'),
       ('Vanille', 'g'),
       ('Amidon', 'g'),
       ('Cacao', 'g'),
       ('Amandes', 'g'),
       ('Fruits confits', 'g');

INSERT INTO category (categorie)
VALUES ('Viennoiserie'), ('Baguette'), ('Pâtisserie'), ('Pain spécial'), ('Gâteau');

INSERT INTO sous_categorie (nom, categorie_id)
VALUES
       -- Sous-catégories pour Viennoiserie (categorie_id = 1)
       ('Croissant', 1),
       ('Pain au chocolat', 1),
       ('Pain aux raisins', 1),
       ('Brioche', 1),
       ('Chausson aux pommes', 1),

       -- Sous-catégories pour Baguette (categorie_id = 2)
       ('Tradition', 2),
       ('Classique', 2),
       ('Demi-baguette', 2),
       ('Baguette viennoise', 2),
       ('Baguette aux graines', 2),

       -- Sous-catégories pour Pâtisserie (categorie_id = 3)
       ('Éclair', 3),
       ('Tartelette', 3),
       ('Macaron', 3),
       ('Mille-feuille', 3),
       ('Religieuse', 3),

       -- Sous-catégories pour Pain spécial (categorie_id = 4)
       ('Pain complet', 4),
       ('Pain aux céréales', 4),
       ('Pain de seigle', 4),
       ('Pain aux noix', 4),
       ('Pain sans gluten', 4),

       -- Sous-catégories pour Gâteau (categorie_id = 5)
       ('Forêt-Noire', 5),
       ('Opéra', 5),
       ('Tarte aux fruits', 5),
       ('Cheesecake', 5),
       ('Moelleux au chocolat', 5);


INSERT INTO produit (nom_produit, prix, categorie_id)
VALUES
       -- Produits pour Viennoiserie (categorie_id = 1)
       ('Croissant', 1.20, 1),
       ('Pain au chocolat', 1.30, 1),
       ('Pain aux raisins', 1.50, 1),
       ('Brioche tressée', 2.50, 1),
       ('Chausson aux pommes', 1.80, 1),

       -- Produits pour Baguette (categorie_id = 2)
       ('Baguette Tradition', 0.90, 2),
       ('Baguette Classique', 0.80, 2),
       ('Demi-baguette', 0.50, 2),
       ('Baguette viennoise sucrée', 1.50, 2),
       ('Baguette aux graines', 1.20, 2),

       -- Produits pour Pâtisserie (categorie_id = 3)
       ('Éclair au chocolat', 2.50, 3),
       ('Tartelette aux fraises', 3.00, 3),
       ('Macaron pistache', 1.80, 3),
       ('Mille-feuille vanille', 2.80, 3),
       ('Religieuse au café', 3.20, 3),

       -- Produits pour Pain spécial (categorie_id = 4)
       ('Pain complet 500g', 2.00, 4),
       ('Pain aux céréales 400g', 2.50, 4),
       ('Pain de seigle 600g', 3.00, 4),
       ('Pain aux noix 400g', 3.20, 4),
       ('Pain sans gluten 350g', 3.50, 4),

       -- Produits pour Gâteau (categorie_id = 5)
       ('Forêt-Noire', 15.00, 5),
       ('Opéra', 12.00, 5),
       ('Tarte aux fruits rouges', 18.00, 5),
       ('Cheesecake au citron', 14.00, 5),
       ('Moelleux au chocolat', 10.00, 5);


INSERT INTO status_commande (status)
VALUES ('En préparation'),
       ('Prête à être livrée'),
       ('Livrée'),
       ('En attente'),
       ('Annulée');

INSERT INTO etat_stock (etat)
VALUES ('Entrée'),
       ('Sorti'),
       ('Perimé');


INSERT INTO achat_ingredient (prix_unitaire, achete_le, qte, ingredient_id)
VALUES (1.50, '2024-12-01', 100, 1),  -- Farine
       (0.05, '2024-12-01', 200, 2),  -- Levure
       (0.02, '2024-12-01', 150, 3),  -- Sucre
       (0.01, '2024-12-01', 100, 4),  -- Sel
       (1.20, '2024-12-01', 50, 5),   -- Beurre
       (1.50, '2024-12-01', 10, 6),   -- Lait
       (0.20, '2024-12-01', 30, 7),   -- Oeuf
       (2.00, '2024-12-01', 100, 8),  -- Chocolat
       (0.80, '2024-12-01', 40, 9),   -- Crème
       (1.00, '2024-12-01', 60, 10),  -- Miel
       (1.50, '2024-12-01', 80, 11),  -- Vanille
       (2.00, '2024-12-01', 120, 12), -- Amidon
       (1.80, '2024-12-01', 150, 13), -- Cacao
       (2.50, '2024-12-01', 50, 14),  -- Amandes
       (2.00, '2024-12-01', 200, 15);
-- Fruits confits




-- Insertion des ingrédients achetés (Entrée)
-- Farine
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (100.00, 1, 1, '2024-12-01'), -- 100 kg de Farine (Entrée)
       (50.00, 1, 1, '2024-12-10');
-- 50 kg de Farine (Entrée)

-- Levure
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (20.00, 1, 2, '2024-12-01'), -- 20 kg de Levure (Entrée)
       (10.00, 1, 2, '2024-12-15');
-- 10 kg de Levure (Entrée)

-- Sucre
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (30.00, 1, 3, '2024-12-01'), -- 30 kg de Sucre (Entrée)
       (15.00, 1, 3, '2024-12-05');
-- 15 kg de Sucre (Entrée)

-- Beurre
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (50.00, 1, 5, '2024-12-01'), -- 50 kg de Beurre (Entrée)
       (25.00, 1, 5, '2024-12-12');
-- 25 kg de Beurre (Entrée)

-- Lait
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (200.00, 1, 6, '2024-12-01'), -- 200 L de Lait (Entrée)
       (100.00, 1, 6, '2024-12-20');
-- 100 L de Lait (Entrée)

-- Oeufs
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (1000.00, 1, 7, '2024-12-01'), -- 1000 oeufs (Entrée)
       (500.00, 1, 7, '2024-12-15');
-- 500 oeufs (Entrée)

-- Chocolat
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (10.00, 1, 8, '2024-12-01'), -- 10 kg de Chocolat (Entrée)
       (5.00, 1, 8, '2024-12-10');
-- 5 kg de Chocolat (Entrée)

-- Café
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (5.00, 1, 9, '2024-12-01');
-- 5 kg de Café (Entrée)

-- Pommes
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (30.00, 1, 11, '2024-12-01');
-- 30 kg de Pommes (Entrée)

-- Utilisation des ingrédients dans la fabrication (Sortie)
-- Farine utilisée pour la production de Croissants et de Baguettes
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (5.00, 2, 1, '2024-12-02'), -- 5 kg de Farine pour la production de Croissants
       (10.00, 2, 1, '2024-12-03');
-- 10 kg de Farine pour la production de Baguettes

-- Levure utilisée pour la production de Croissants et de Bâtard
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (0.5, 2, 2, '2024-12-02'), -- 0.5 kg de Levure pour la production de Croissants
       (0.3, 2, 2, '2024-12-03');
-- 0.3 kg de Levure pour la production de Bâtard

-- Sucre utilisé pour la production de Croissants et de Pain au chocolat
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (0.2, 2, 3, '2024-12-02'), -- 0.2 kg de Sucre pour la production de Croissants
       (0.3, 2, 3, '2024-12-03');
-- 0.3 kg de Sucre pour la production de Pain au chocolat

-- Beurre utilisé pour la production de Croissants et de Pain au chocolat
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (2.0, 2, 5, '2024-12-02'), -- 2 kg de Beurre pour la production de Croissants
       (3.0, 2, 5, '2024-12-03');
-- 3 kg de Beurre pour la production de Pain au chocolat

-- Lait utilisé pour la production de Bâtard et de Pain de campagne
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (5.0, 2, 6, '2024-12-02'), -- 5 L de Lait pour la production de Bâtard
       (10.0, 2, 6, '2024-12-03');
-- 10 L de Lait pour la production de Pain de campagne

-- Oeufs utilisés pour la production de Croissants
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (50.0, 2, 7, '2024-12-02');
-- 50 Oeufs pour la production de Croissants

-- Chocolat utilisé pour la production de Pain au chocolat
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (2.0, 2, 8, '2024-12-02');
-- 2 kg de Chocolat pour la production de Pain au chocolat

-- Pommes utilisées pour la production de Tarte aux pommes
INSERT INTO stock_ingredient (qte, etat_stock_id, ingredient_id, cree_le)
VALUES (5.0, 2, 11, '2024-12-05'); -- 5 kg de Pommes pour la production de Tarte aux pommes






INSERT INTO production (produit_le, qte, produit_id)
VALUES ('2024-12-02', 100, 1), -- Croissant
       ('2024-12-02', 80, 2),  -- Pain au chocolat
       ('2024-12-02', 150, 3), -- Baguette tradition
       ('2024-12-02', 120, 4), -- Bâtard
       ('2024-12-02', 100, 5), -- Pain de campagne
       ('2024-12-02', 90, 6),  -- Pain complet
       ('2024-12-02', 70, 7),  -- Pain de mie
       ('2024-12-02', 50, 8),  -- Pain de seigle
       ('2024-12-02', 40, 9),  -- Éclair au chocolat
       ('2024-12-02', 60, 10), -- Éclair au café
       ('2024-12-02', 30, 11), -- Tarte au citron
       ('2024-12-02', 25, 12), -- Tarte aux pommes
       ('2024-12-02', 20, 13), -- Gâteau au chocolat
       ('2024-12-02', 15, 14), -- Gâteau fraisier
       ('2024-12-02', 80, 15); -- Pain viennois


INSERT INTO commande (date_commande, qte_commande, total_addition, total_paye, prix_unitaire, status_commande_id,
                      produit_id)
VALUES ('2024-12-02', 10, 12.00, 12.00, 1.20, 1, 1), -- Croissant
       ('2024-12-02', 15, 22.50, 22.50, 1.50, 2, 2), -- Pain au chocolat
       ('2024-12-02', 20, 40.00, 40.00, 2.00, 3, 3), -- Baguette tradition
       ('2024-12-02', 10, 25.00, 25.00, 2.50, 1, 4), -- Bâtard
       ('2024-12-02', 5, 15.00, 15.00, 3.00, 3, 5); -- Pain de campagne


INSERT INTO detail_commande (qte_livree, date_livraison, montant_paye, commande_id)
VALUES (10, '2024-12-02', 12.00, 1), -- Croissant
       (15, '2024-12-02', 22.50, 2), -- Pain au chocolat
       (20, '2024-12-02', 40.00, 3), -- Baguette tradition
       (10, '2024-12-02', 25.00, 4), -- Bâtard
       (5, '2024-12-02', 15.00, 5);
-- Pain de campagne


-- Recettes pour fabriquer les produits de la table `produit`
-- Chaque recette fait correspondre un produit avec ses ingrédients et leurs quantités.

-- **Croissant**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.5, 'kg', 1, 1), -- Farine pour Croissant
       (0.02, 'g', 1, 2), -- Levure pour Croissant
       (0.05, 'g', 1, 3), -- Sucre pour Croissant
       (0.01, 'g', 1, 4), -- Sel pour Croissant
       (0.10, 'g', 1, 5), -- Beurre pour Croissant
       (0.10, 'L', 1, 6), -- Lait pour Croissant
       (0.1, 'unité', 1, 7);
-- Oeuf pour Croissant

-- **Pain au chocolat**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.5, 'kg', 2, 1),    -- Farine pour Pain au chocolat
       (0.02, 'g', 2, 2),    -- Levure pour Pain au chocolat
       (0.05, 'g', 2, 3),    -- Sucre pour Pain au chocolat
       (0.01, 'g', 2, 4),    -- Sel pour Pain au chocolat
       (0.10, 'g', 2, 5),    -- Beurre pour Pain au chocolat
       (0.10, 'L', 2, 6),    -- Lait pour Pain au chocolat
       (0.1, 'unité', 2, 7), -- Oeuf pour Pain au chocolat
       (0.20, 'g', 2, 8);
-- Chocolat pour Pain au chocolat

-- **Baguette tradition**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.4, 'kg', 3, 1), -- Farine pour Baguette tradition
       (0.01, 'g', 3, 2), -- Levure pour Baguette tradition
       (0.01, 'g', 3, 3), -- Sucre pour Baguette tradition
       (0.02, 'g', 3, 4), -- Sel pour Baguette tradition
       (0.20, 'L', 3, 6);
-- Lait pour Baguette tradition

-- **Bâtard**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.5, 'kg', 4, 1), -- Farine pour Bâtard
       (0.01, 'g', 4, 2), -- Levure pour Bâtard
       (0.02, 'g', 4, 3), -- Sucre pour Bâtard
       (0.01, 'g', 4, 4), -- Sel pour Bâtard
       (0.30, 'L', 4, 6);
-- Lait pour Bâtard

-- **Pain de campagne**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.45, 'kg', 5, 1), -- Farine pour Pain de campagne
       (0.03, 'g', 5, 2),  -- Levure pour Pain de campagne
       (0.01, 'g', 5, 3),  -- Sucre pour Pain de campagne
       (0.01, 'g', 5, 4),  -- Sel pour Pain de campagne
       (0.25, 'L', 5, 6);
-- Lait pour Pain de campagne

-- **Pain complet**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.4, 'kg', 6, 1), -- Farine pour Pain complet
       (0.02, 'g', 6, 2), -- Levure pour Pain complet
       (0.01, 'g', 6, 3), -- Sucre pour Pain complet
       (0.01, 'g', 6, 4), -- Sel pour Pain complet
       (0.20, 'L', 6, 6);
-- Lait pour Pain complet

-- **Pain de mie**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.45, 'kg', 7, 1), -- Farine pour Pain de mie
       (0.02, 'g', 7, 2),  -- Levure pour Pain de mie
       (0.01, 'g', 7, 3),  -- Sucre pour Pain de mie
       (0.02, 'g', 7, 4),  -- Sel pour Pain de mie
       (0.20, 'L', 7, 6);
-- Lait pour Pain de mie

-- **Pain de seigle**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.3, 'kg', 8, 1), -- Farine pour Pain de seigle
       (0.03, 'g', 8, 2), -- Levure pour Pain de seigle
       (0.01, 'g', 8, 3), -- Sucre pour Pain de seigle
       (0.02, 'g', 8, 4), -- Sel pour Pain de seigle
       (0.25, 'L', 8, 6);
-- Lait pour Pain de seigle

-- **Éclair au chocolat**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.15, 'kg', 9, 1),   -- Farine pour Éclair au chocolat
       (0.05, 'g', 9, 2),    -- Levure pour Éclair au chocolat
       (0.05, 'g', 9, 3),    -- Sucre pour Éclair au chocolat
       (0.01, 'g', 9, 4),    -- Sel pour Éclair au chocolat
       (0.10, 'g', 9, 5),    -- Beurre pour Éclair au chocolat
       (0.10, 'L', 9, 6),    -- Lait pour Éclair au chocolat
       (0.1, 'unité', 9, 7), -- Oeuf pour Éclair au chocolat
       (0.20, 'g', 9, 8);
-- Chocolat pour Éclair au chocolat

-- **Éclair au café**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.15, 'kg', 10, 1),   -- Farine pour Éclair au café
       (0.05, 'g', 10, 2),    -- Levure pour Éclair au café
       (0.05, 'g', 10, 3),    -- Sucre pour Éclair au café
       (0.01, 'g', 10, 4),    -- Sel pour Éclair au café
       (0.10, 'g', 10, 5),    -- Beurre pour Éclair au café
       (0.10, 'L', 10, 6),    -- Lait pour Éclair au café
       (0.1, 'unité', 10, 7), -- Oeuf pour Éclair au café
       (0.10, 'g', 10, 9);
-- Café pour Éclair au café

-- **Tarte au citron**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.2, 'kg', 11, 1),    -- Farine pour Tarte au citron
       (0.10, 'g', 11, 2),    -- Levure pour Tarte au citron
       (0.05, 'g', 11, 3),    -- Sucre pour Tarte au citron
       (0.02, 'g', 11, 4),    -- Sel pour Tarte au citron
       (0.30, 'g', 11, 5),    -- Beurre pour Tarte au citron
       (0.2, 'L', 11, 6),     -- Lait pour Tarte au citron
       (0.5, 'unité', 11, 7), -- Oeuf pour Tarte au citron
       (0.05, 'g', 11, 10);
-- Miel pour Tarte au citron

-- **Tarte aux pommes**
INSERT INTO recette (qte, unite_mesure, produit_id, ingredient_id)
VALUES (0.2, 'kg', 12, 1),    -- Farine pour Tarte aux pommes
       (0.10, 'g', 12, 2),    -- Levure pour Tarte aux pommes
       (0.05, 'g', 12, 3),    -- Sucre pour Tarte aux pommes
       (0.02, 'g', 12, 4),    -- Sel pour Tarte aux pommes
       (0.30, 'g', 12, 5),    -- Beurre pour Tarte aux pommes
       (0.3, 'L', 12, 6),     -- Lait pour Tarte aux pommes
       (0.5, 'unité', 12, 7), -- Oeuf pour Tarte aux pommes
       (0.1, 'g', 12, 11); -- Pommes pour Tarte aux pommes

INSERT INTO vente (vendu_le, prix_unitaire, qte, produit_id)
VALUES
       ('2025-01-01', 1.20, 5, 1), -- Croissant
       ('2025-01-02', 1.30, 3, 2), -- Pain au chocolat
       ('2025-01-02', 1.50, 4, 3), -- Pain aux raisins
       ('2025-01-03', 2.50, 2, 4), -- Brioche tressée
       ('2025-01-03', 1.80, 6, 5), -- Chausson aux pommes
       ('2025-01-04', 0.90, 10, 6), -- Baguette Tradition
       ('2025-01-04', 0.80, 8, 7), -- Baguette Classique
       ('2025-01-05', 0.50, 12, 8), -- Demi-baguette
       ('2025-01-05', 1.50, 3, 9), -- Baguette viennoise sucrée
       ('2025-01-06', 1.20, 7, 10), -- Baguette aux graines
       ('2025-01-06', 2.50, 4, 11), -- Éclair au chocolat
       ('2025-01-07', 3.00, 2, 12), -- Tartelette aux fraises
       ('2025-01-07', 1.80, 8, 13), -- Macaron pistache
       ('2025-01-08', 2.80, 3, 14), -- Mille-feuille vanille
       ('2025-01-08', 3.20, 5, 15), -- Religieuse au café
       ('2025-01-09', 2.00, 9, 16), -- Pain complet 500g
       ('2025-01-09', 2.50, 7, 17), -- Pain aux céréales 400g
       ('2025-01-10', 3.00, 4, 18), -- Pain de seigle 600g
       ('2025-01-10', 3.20, 6, 19), -- Pain aux noix 400g
       ('2025-01-11', 3.50, 3, 20); -- Pain sans gluten 350g
