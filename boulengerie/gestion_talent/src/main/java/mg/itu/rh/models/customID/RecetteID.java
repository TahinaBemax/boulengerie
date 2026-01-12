package mg.itu.rh.models.customID;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Setter
@Getter
public class RecetteID implements Serializable {
    @Column(name = "produit_id", nullable = false)
    Integer produitID;
    @Column(name = "ingredient_id", nullable = false)
    Integer ingredientID;

    // Override equals and hashCode for composite keys
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RecetteID that = (RecetteID) o;
        return Objects.equals(produitID, that.produitID) &&
                Objects.equals(ingredientID, that.ingredientID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(produitID, ingredientID);
    }
}
