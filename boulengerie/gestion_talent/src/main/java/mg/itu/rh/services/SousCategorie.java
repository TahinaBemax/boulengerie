package mg.itu.rh.services;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;
import mg.itu.rh.models.categorie.Category;

@Setter
@Getter
@Entity
@Table(name = "sous_categorie")
public class SousCategorie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sous_categorie_id")
    Integer id;

    @NotNull
    @NotBlank
    @Column(nullable = false, unique = true)
    String nom;

    @ManyToOne
    @JoinColumn(name = "categorie_id", nullable = false)
    @NotNull
    Category category;
}
