package ProjetEcole.BackendProjet.domain;

import ProjetEcole.BackendProjet.ennum.MotifAbsence;
import ProjetEcole.BackendProjet.ennum.Seance;
import ProjetEcole.BackendProjet.ennum.TypeStatut;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "absences")
public class Absence extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_absence")
    @SequenceGenerator(
            name = "seq_app_absence",
            sequenceName = "seq_app_absence",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    // --- Relations ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    // --- Données ---

    private LocalDate dateAbsence;

    @Enumerated(EnumType.STRING)
    private Seance seance;

    @Enumerated(EnumType.STRING)
    private MotifAbsence motifAbsence;

}
