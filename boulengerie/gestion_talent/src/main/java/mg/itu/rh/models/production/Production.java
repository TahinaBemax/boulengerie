package mg.itu.rh.models.production;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.produit.Produit;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.Date;

@Entity
@Setter
@Getter
public class Production {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "production_id")
    Integer id;

    @Temporal(TemporalType.DATE)
    @Column(name = "produit_le", nullable = false)
    @NotNull(message = "Date de production obligatoire")
    Date produitLe = new Date();

    @Positive
    int qte;

    @OneToOne
    @JoinColumn(name = "produit_id", nullable = false)
    @NotNull(message = "Produit obligaoire")
    Produit produit;
}
