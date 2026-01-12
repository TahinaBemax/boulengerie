package mg.itu.rh.models.vente;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.commande.Client;
import mg.itu.rh.models.personne.Vendeur;
import mg.itu.rh.models.produit.Produit;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Setter
@Getter
public class Vente {
    @Id
    @Column(name = "vente_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    Date venduLe = new Date();

    @Column(name = "prix_unitaire", columnDefinition = "NUMERIC")
    @PositiveOrZero
    double prixUnitaire = 0;

    @Positive
    int qte;

    @Positive
    double commission;

    @OneToOne
    @JoinColumn(name = "produit_id", nullable = false)
    @NotNull
    Produit produit;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    @NotNull
    Client client;

    @ManyToOne
    @JoinColumn(name = "vendeur_id", nullable = false)
    @NotNull
    Vendeur vendeur;
}
