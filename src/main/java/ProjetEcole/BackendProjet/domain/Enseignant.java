package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "enseignants")
public class Enseignant  extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_enseignant")
    @SequenceGenerator(name = "seq_app_enseignant", sequenceName = "seq_app_enseignant", initialValue = 1001, allocationSize = 1)
    @EqualsAndHashCode.Include
    private Long id;

    private Long utilisateurId;

    private String contact;

    private String specialite;

    private Integer heuresSemaine;

    private String nom;

    private String prenom;
}
