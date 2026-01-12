package mg.itu.rh.models.produit;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.categorie.Category;
import mg.itu.rh.models.recette.Recette;

import java.util.List;

@Entity
@Setter
@Getter
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "produit_id")
    Integer id;

    @Column(columnDefinition = "NUMERIC")
    @Positive(message = "Le prix doit être positive")
    double prix;

    @Column(name = "nom_produit", nullable = false)
    @NotBlank(message = "Le nom du produit est obligatoire")
    String nomProduit;

    @OneToOne
    @JoinColumn(name = "categorie_id", nullable = false)
    @NotNull(message = "Categorie est obligatoire")
    Category category;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    private List<Recette> recettes;

}
