package mg.itu.rh.models.commande;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mg.itu.rh.models.produit.Produit;

import java.util.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "commande_id")
    Integer id;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_commande", nullable = false)
    @FutureOrPresent
    Date dateCommande = new Date();

    @Column(name = "qte_commande")
    @PositiveOrZero
    int qteCommande;

    @Column(name = "total_addition", columnDefinition = "NUMERIC")
    @PositiveOrZero
    double totalAddiation;

    @Column(name = "total_paye", columnDefinition = "NUMERIC")
    @PositiveOrZero
    double totalPaye;

    @Column(name = "prix_unitaire", columnDefinition = "NUMERIC")
    @PositiveOrZero
    double prixUnitaire;

    @OneToOne
    @JoinColumn(name = "produit_id", nullable = false)
    @NotNull
    Produit produit;

    @OneToOne
    @JoinColumn(name = "status_commande_id", nullable = false)
    @NotNull
    StatusCommande statusCommande;

    @OneToOne
    @JoinColumn(name = "tables_id", nullable = false)
    @NotNull
    Tables table;


}
