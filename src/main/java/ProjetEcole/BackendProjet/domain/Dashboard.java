package ProjetEcole.BackendProjet.domain;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "dashboard")
public class Dashboard  extends AbstractAuditEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_dashboards")
    @SequenceGenerator(name = "seq_app_dashboards", sequenceName = "seq_app_dashboards",
            initialValue = 1010, allocationSize = 5)
    @EqualsAndHashCode.Include
    private Long id;
    @Column(name = "total_eleves", nullable = false)
    private Long totalEleves = 0L;

    @Column(name = "total_enseignants", nullable = false)
    private Long totalEnseignants = 0L;

    @Column(name = "total_cours", nullable = false)
    private Long totalCours = 0L;

    @Column(name = "nouvelles_inscriptions_mois")
    private Integer nouvellesInscriptionsMois = 0;

}
