package mg.itu.rh.models.recette;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.Ingredient;
import mg.itu.rh.models.customID.RecetteID;
import mg.itu.rh.models.produit.Produit;

@Entity(name = "recette")
@Setter
@Getter
public class Recette {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recette_id", columnDefinition = "NUMERIC")
    Integer id;

    @Positive
    @Column(columnDefinition = "NUMERIC")
    double qte;

    @Column(name = "unite_mesure", nullable = false)
    @NotBlank
    String uniteMesure;

    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    @NotNull
    Produit produit;

    @ManyToOne()
    @JoinColumn(name = "ingredient_id", nullable = false)
    @NotNull
    Ingredient ingredient;
}
