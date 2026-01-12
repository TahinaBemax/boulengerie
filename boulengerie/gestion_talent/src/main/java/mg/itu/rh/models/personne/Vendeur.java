package mg.itu.rh.models.personne;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mg.itu.rh.models.vente.Vente;
import mg.itu.rh.services.MinTotalVente;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Vendeur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vendeur_id")
    Integer id;

    @NotNull
    @NotBlank
    @Column(name = "nom_vendeur")
    String nomVendeur;

    @OneToMany(mappedBy = "vendeur", cascade = CascadeType.ALL)
    @Column(insertable = false, updatable = false)
    List<Vente> ventes;

    @NotNull
    @OneToOne()
    @JoinColumn(name = "sexe_id", nullable = false)
    Sexe sexe;


    public double getTotalCommission(){
        double somme = 0;
        double sommeHorsCommission = 0;
        //minimum pour avoir le commission
        double min = 0;

        if (ventes == null || ventes.size() == 0)
            return 0;

        for (Vente vente : ventes) {
            sommeHorsCommission +=  vente.getQte() * vente.getPrixUnitaire();

            if (sommeHorsCommission >= min){
                double totalCommission = (vente.getCommission() / 100) * vente.getQte() * vente.getPrixUnitaire();
                somme += totalCommission;
            }
        }

        return somme;
    }

}
