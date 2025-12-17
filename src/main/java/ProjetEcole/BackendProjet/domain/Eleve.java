package ProjetEcole.BackendProjet.domain;

import ProjetEcole.BackendProjet.ennum.Genre;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "eleves")
public class Eleve extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_eleve")
    @SequenceGenerator(
            name = "seq_app_eleve",
            sequenceName = "seq_app_eleve",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "classe_id")
    private Classe classe;

    @Column(unique = true)
    private String numeroMatricule;

    private LocalDate dateInscription;

    @Enumerated(EnumType.STRING)
    private Genre genre;
}
