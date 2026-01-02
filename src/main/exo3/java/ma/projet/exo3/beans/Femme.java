package ma.projet.exo3.beans;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@DiscriminatorValue("Femme")
@NamedNativeQuery(
        name = "Femme.countChildrenBetween",
        query = "SELECT COUNT(*) as nb FROM mariage WHERE femme_id = :idFemme AND date_debut BETWEEN :d1 AND :d2",
        resultSetMapping = "Mapping.CountChildren"
)
@SqlResultSetMapping(
        name = "Mapping.CountChildren",
        columns = @ColumnResult(name = "nb")
)
public class Femme extends Personne {

    @OneToMany(mappedBy = "femme", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mariage> mariages;

    public Femme() {
        super();
    }

    public Femme(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }
}
