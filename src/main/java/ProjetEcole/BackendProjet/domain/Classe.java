package ProjetEcole.BackendProjet.domain;

import ProjetEcole.BackendProjet.ennum.Niveau;
import ProjetEcole.BackendProjet.ennum.Section;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "classes")
public class Classe  extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_bulletin")
    @SequenceGenerator(
            name = "seq_app_bulletin",
            sequenceName = "seq_app_bulletin",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    @Enumerated(EnumType.STRING)
    private Niveau niveau;

    @Enumerated(EnumType.STRING)
    private Section section;

    @Column(name = "capacite_max")
    private Integer capaciteMax;

    @Column(name = "salle")
    private String salle;

}
