package mg.itu.rh.models.commande;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mg.itu.rh.models.vente.Vente;

import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    Integer id;

    @NotNull
    @NotBlank
    @Column(name = "nom_client")
    String nomClient;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    @Column(insertable = false, updatable = false)
    List<Vente> ventes;
}
