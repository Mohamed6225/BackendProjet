package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "notes")
public class Note  extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_note")
    @SequenceGenerator(
            name = "seq_app_note",
            sequenceName = "seq_app_note",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    // --- Relations ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id", nullable = false)
    private Eleve eleve;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluation_id", nullable = false)
    private Evaluation evaluation;

    // --- Données ---

    @Column(precision = 5, scale = 2)
    private BigDecimal note;

    private String appreciation;

    private LocalDateTime dateSaisie;
}
