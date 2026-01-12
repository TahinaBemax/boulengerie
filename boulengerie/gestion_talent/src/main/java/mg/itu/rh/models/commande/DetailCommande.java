package mg.itu.rh.models.commande;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Setter
@Getter
public class DetailCommande {
    @Id
    @Column(name = "detail_commande_id")
    Integer id;

    @Column(name = "qte_livree")
    int qteLivree;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_livraison", nullable = false)
    Date dateLivraison;

    @Column(name = "montant_paye", nullable = false, columnDefinition = "NUMERIC")
    double montantPaye;

    @OneToOne
    @JoinColumn(name = "commande_id", nullable = false)
    Commande commande;
}
