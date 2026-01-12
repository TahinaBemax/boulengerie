package mg.itu.rh.models.ingredient;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mg.itu.rh.models.Ingredient;
import mg.itu.rh.models.stock.EtatStock;

import java.util.Date;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StockIngredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_ingredient_id")
    Integer id;

    @Column(columnDefinition = "NUMERIC")
    @Positive
    double qte;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    @NotNull
    Date creeLe;

    @OneToOne
    @JoinColumn(nullable = false, name = "etat_stock_id")
    @NotNull
    EtatStock etat;

    @OneToOne
    @JoinColumn(nullable = false, name = "ingredient_id")
    @NotNull
    Ingredient ingredient;
}
