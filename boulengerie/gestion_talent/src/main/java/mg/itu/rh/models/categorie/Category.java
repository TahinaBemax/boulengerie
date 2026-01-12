package mg.itu.rh.models.categorie;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categorie_id")
    Integer id;

    @Column(nullable = false, unique = true)
    @NonNull
    @NotBlank(message = "Le champ categorie est obligatoire.")
    String categorie;
}
