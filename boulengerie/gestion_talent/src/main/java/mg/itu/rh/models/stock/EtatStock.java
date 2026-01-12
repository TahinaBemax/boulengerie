package mg.itu.rh.models.stock;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class EtatStock {
    @Id
    @Column(name = "etat_stock_id")
    Integer id;

    String etat;
}
