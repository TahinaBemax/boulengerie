package mg.itu.rh.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.recette.Recette;

import java.util.List;

@Entity
@Setter
@Getter
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "ingredient_seq")
    @SequenceGenerator(name = "ingredient_seq", sequenceName = "ingredient_ingredient_id_seq", allocationSize = 1)
    @Column(name = "ingredient_id")
    Integer id;

    @NotBlank(message = "Nom obligatoire!")
    String nom;

    @NotBlank(message = "Unité de mésure obligatoire!")
    String unite_mesure;

    @OneToMany(mappedBy = "ingredient", cascade = CascadeType.ALL)
    private List<Recette> recettes;
}
