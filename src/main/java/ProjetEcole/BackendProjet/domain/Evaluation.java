package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "evaluations")
public class Evaluation extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_evaluation")
    @SequenceGenerator(
            name = "seq_app_evaluation",
            sequenceName = "seq_app_evaluation",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    // --- Relation vers Matiere ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matiere_id", nullable = false)
    private Matiere matiere;

    // --- Relation vers Enseignant ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enseignant_id", nullable = false)
    private Enseignant enseignant;

    // --- Données ---
    private String typeEvaluation;

    private String titre;

    private String description;

    @Column(precision = 5, scale = 2)
    private BigDecimal coefficient;

    @Column(precision = 5, scale = 2)
    private BigDecimal noteMax;
}
