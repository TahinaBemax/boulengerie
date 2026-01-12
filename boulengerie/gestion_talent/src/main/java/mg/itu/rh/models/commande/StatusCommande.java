package mg.itu.rh.models.commande;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class StatusCommande {
    @Id
    @Column(name = "status_commande_id")
    Integer id;

    @Column(unique = true, nullable = false)
    String status;
}
