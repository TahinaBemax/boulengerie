CREATE TABLE ingredient
(
    ingredient_id SERIAL,
    nom           VARCHAR(255) NOT NULL,
    unite_mesure  VARCHAR(50),
    PRIMARY KEY (ingredient_id),
    UNIQUE (nom)
);

CREATE TABLE category
(
    categorie_id SERIAL,
    categorie    VARCHAR(255) NOT NULL,
    PRIMARY KEY (categorie_id),
    UNIQUE (categorie)
);

CREATE TABLE achat_ingredient
(
    achat_ingredient_id SERIAL,
    prix_unitaire       NUMERIC(15, 2)   NOT NULL DEFAULT 0.00,
    achete_le           DATE             NOT NULL DEFAULT CURRENT_DATE,
    qte                 DOUBLE PRECISION NOT NULL DEFAULT 0,
    ingredient_id       INTEGER          NOT NULL,
    PRIMARY KEY (achat_ingredient_id),
    FOREIGN KEY (ingredient_id) REFERENCES ingredient (ingredient_id)
);

CREATE TABLE status_commande
(
    status_commande_id SERIAL,
    status             VARCHAR(255) NOT NULL,
    PRIMARY KEY (status_commande_id),
    UNIQUE (status)
);

CREATE TABLE etat_stock
(
    etat_stock_id SERIAL,
    etat          VARCHAR(255) NOT NULL,
    PRIMARY KEY (etat_stock_id),
    UNIQUE (etat)
);

CREATE TABLE tables
(
    tables_id SERIAL,
    numero    INTEGER NOT NULL,
    PRIMARY KEY (tables_id),
    UNIQUE (numero)
);

CREATE TABLE sous_categorie
(
    sous_categorie_id SERIAL,
    nom               VARCHAR(255) NOT NULL,
    categorie_id      INTEGER      NOT NULL,
    PRIMARY KEY (sous_categorie_id),
    UNIQUE (nom),
    FOREIGN KEY (categorie_id) REFERENCES category (categorie_id)
);

CREATE TABLE client
(
    client_id  SERIAL,
    nom_client VARCHAR(255) NOT NULL,
    PRIMARY KEY (client_id)
);

CREATE TABLE vendeur
(
    vendeur_id  SERIAL,
    nom_vendeur VARCHAR(255) NOT NULL,
    sexe_id INTEGER NOT NULL,
    PRIMARY KEY (vendeur_id),
    FOREIGN KEY (sexe_id) REFERENCES sexe (sexe_id)
);

CREATE TABLE sexe
(
    sexe_id SERIAL,
    sexe    VARCHAR(255) NOT NULL,
    PRIMARY KEY (sexe_id),
    UNIQUE (sexe)
);


CREATE TABLE produit
(
    produit_id   SERIAL,
    prix         NUMERIC(15, 2) NOT NULL DEFAULT 0.0,
    nom_produit  VARCHAR(255)   NOT NULL,
    categorie_id INTEGER        NOT NULL,
    PRIMARY KEY (produit_id),
    UNIQUE (nom_produit),
    FOREIGN KEY (categorie_id) REFERENCES category (categorie_id)
);

CREATE TABLE vente
(
    vente_id      SERIAL,
    vendu_le      DATE             NOT NULL DEFAULT CURRENT_DATE,
    prix_unitaire NUMERIC(15, 2)   NOT NULL DEFAULT 0.0,
    qte           INTEGER          NOT NULL DEFAULT 1,
    commission    DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    vendeur_id    INTEGER          NOT NULL,
    client_id     INTEGER          NOT NULL,
    produit_id    INTEGER          NOT NULL,
    PRIMARY KEY (vente_id),
    FOREIGN KEY (vendeur_id) REFERENCES vendeur (vendeur_id),
    FOREIGN KEY (client_id) REFERENCES client (client_id),
    FOREIGN KEY (produit_id) REFERENCES produit (produit_id)
);

CREATE TABLE stock_ingredient
(
    stock_ingredient_id SERIAL,
    qte                 NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    cree_le             DATE           NOT NULL DEFAULT CURRENT_DATE,
    etat_stock_id       INTEGER        NOT NULL,
    ingredient_id       INTEGER        NOT NULL,
    PRIMARY KEY (stock_ingredient_id),
    FOREIGN KEY (etat_stock_id) REFERENCES etat_stock (etat_stock_id),
    FOREIGN KEY (ingredient_id) REFERENCES ingredient (ingredient_id)
);

CREATE TABLE production
(
    production_id SERIAL,
    produit_le    DATE    NOT NULL DEFAULT CURRENT_DATE,
    qte           INTEGER NOT NULL DEFAULT 0.0,
    produit_id    INTEGER NOT NULL,
    PRIMARY KEY (production_id),
    FOREIGN KEY (produit_id) REFERENCES produit (produit_id)
);

CREATE TABLE commande
(
    commande_id        SERIAL,
    date_commande      DATE           NOT NULL DEFAULT CURRENT_DATE,
    qte_commande       INTEGER        NOT NULL DEFAULT 1,
    total_addition     NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    total_paye         NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    prix_unitaire      NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    tables_id          INTEGER        NOT NULL,
    status_commande_id INTEGER        NOT NULL,
    produit_id         INTEGER        NOT NULL,
    PRIMARY KEY (commande_id),
    FOREIGN KEY (tables_id) REFERENCES tables (tables_id),
    FOREIGN KEY (status_commande_id) REFERENCES status_commande (status_commande_id),
    FOREIGN KEY (produit_id) REFERENCES produit (produit_id)
);

CREATE TABLE detail_commande
(
    detail_commande_id SERIAL,
    qte_livree         INTEGER        NOT NULL DEFAULT 0,
    date_livraison     DATE           NOT NULL DEFAULT CURRENT_DATE,
    montant_paye       NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    commande_id        INTEGER        NOT NULL,
    PRIMARY KEY (detail_commande_id),
    FOREIGN KEY (commande_id) REFERENCES commande (commande_id)
);

CREATE TABLE recette
(
    recette_id    SERIAL,
    qte           NUMERIC(15, 2) NOT NULL DEFAULT 0,
    unite_mesure  VARCHAR(50)    NOT NULL,
    produit_id    INTEGER        NOT NULL,
    ingredient_id INTEGER        NOT NULL,
    PRIMARY KEY (recette_id),
    FOREIGN KEY (produit_id) REFERENCES produit (produit_id),
    FOREIGN KEY (ingredient_id) REFERENCES ingredient (ingredient_id)
);

CREATE TABLE produit_recommande
(
    recommande_id SERIAL,
    date_recom    DATE    NOT NULL DEFAULT CURRENT_DATE,
    produit_id    INTEGER NOT NULL,
    PRIMARY KEY (recommande_id),
    FOREIGN KEY (produit_id) REFERENCES produit (produit_id)
);
