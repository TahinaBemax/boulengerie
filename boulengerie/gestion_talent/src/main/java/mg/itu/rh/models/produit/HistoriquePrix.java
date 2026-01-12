package mg.itu.rh.models.produit;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;


@Entity
@Setter
@Getter
public class HistoriquePrix {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "historique_id")
    Integer id;

    @Column(name = "ancien_pirx",columnDefinition = "NUMERIC")
    @PositiveOrZero(message = "Le prix doit être positive")
    BigDecimal ancienPrix;

    @Column(name = "pirx_actuel",columnDefinition = "NUMERIC")
    @PositiveOrZero
    BigDecimal  prixActuel;

    @Column(name = "date_modification", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    LocalDateTime dateModification;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "produit_id")
    Produit produit;
}
