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
@Table(name = "matieres")
public class Matiere extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_matiere")
    @SequenceGenerator(name = "seq_app_matiere", sequenceName = "seq_app_matiere", initialValue = 1001, allocationSize = 1)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(unique = true)
    private String code;

    private String nom;

    private String description;

    private BigDecimal coefficient;

    private String niveau;
}
