package mg.itu.rh.models.produit;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Setter
@Getter
public class ProduitRecommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recommande_id ")
    Integer id;

    @Temporal(TemporalType.DATE)
    @Column(name = "recommande_le", nullable = false)
    @NotNull(message = "Date de recommandatation obligatoire")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
/*    @FutureOrPresent*/
    Date recommandeLe = new Date();

    @NotNull
    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    Produit produit;
}
