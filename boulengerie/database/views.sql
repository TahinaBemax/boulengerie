CREATE VIEW vue_reste_ingredient AS
SELECT
    i.ingredient_id,
    --i.nom AS ingredient_nom,
    COALESCE(SUM(CASE WHEN si.etat_stock_id = 1 THEN si.qte ELSE 0 END), 0) -
    COALESCE(SUM(CASE WHEN si.etat_stock_id = 2 THEN si.qte ELSE 0 END), 0) AS reste
FROM
    ingredient i
    LEFT JOIN
    stock_ingredient si ON i.ingredient_id = si.ingredient_id
GROUP BY
    i.ingredient_id, i.nom;


SELECT
    pr.produit_id,
    COALESCE(SUM(pr.qte), 0) - COALESCE(SUM(v.qte), 0) AS stock_restant
FROM
    production pr
        LEFT JOIN
    vente v ON pr.produit_id = v.produit_id
GROUP BY
    pr.produit_id
ORDER BY
    stock_restant DESC;  -- Classe les produits en fonction de la quantité restante

--COALESCE() : Cette fonction est utilisée pour s'assurer que,
-- si aucune entrée ou sortie n'est trouvée pour un ingrédient, nous retournons 0 au lieu de NULL.
SELECT p.nom_produit , p.prix, pr.produit_le FROM
(SELECT * FROM production prod JOIN recette r ON prod.produit_id = r.produit_id WHERE r.recette_id= :id) as pr
    JOIN produit p ON  pr.produit_id = p.produit_id
;
--liste vente par categorie
SELECT v.vendu_le, v.prix_unitaire,v.qte, p.nom_produit FROM category c
    JOIN produit p ON c.categorie_id = p.categorie_id
    JOIN vente v ON p.produit_id = v.produit_id
    WHERE c.categorie_id= :id ;

--liste vente par sous categorie
SELECT v.vendu_le, v.prix_unitaire,v.qte, p.nom_produit FROM sous_categorie s
    JOIN category c ON c.categorie_id = s.categorie_id
    JOIN produit p ON c.categorie_id = p.categorie_id
    JOIN vente v ON p.produit_id = v.produit_id
    WHERE s.sous_categorie_id= :id ;


SELECT  SUM(v.prix_unitaire * v.qte * (v.commission / 100)), vendeur_id FROM  vente v group by vendeur_id;

