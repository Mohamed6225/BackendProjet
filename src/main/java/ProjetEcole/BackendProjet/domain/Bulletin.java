package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "bulletins")
public class Bulletin extends AbstractAuditEntity  {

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

    // --- Relation vers Eleve ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id", nullable = false)
    private Eleve eleve;

    // --- Données du bulletin ---
    private String periode;

    private Double moyenneGenerale;

    private Integer rangClasse;

    private String appreciationGenerale;
}
