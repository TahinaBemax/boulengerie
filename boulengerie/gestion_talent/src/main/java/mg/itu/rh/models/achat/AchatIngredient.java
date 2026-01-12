package mg.itu.rh.models.achat;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.Ingredient;

import java.util.Date;

@Entity(name="achat_ingredient")
@Setter
@Getter
public class AchatIngredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "achat_ingredient_id")
    Integer id;

    @Column(name = "prix_unitaire", columnDefinition = "NUMERIC")
    @PositiveOrZero
    double prixUnitaire;

    @Column(name = "achete_le", nullable = false)
    @Temporal(TemporalType.DATE)
    @PastOrPresent
    Date acheteLe;

    //@Column(columnDefinition = "NUMERIC")
    @PositiveOrZero
    double qte;

    @OneToOne
    @JoinColumn(name = "ingredient_id", nullable = false)
    @NotNull
    Ingredient ingredient;
}
