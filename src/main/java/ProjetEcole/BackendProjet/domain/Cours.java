package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "cours")
public class Cours extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_cours")
    @SequenceGenerator(name = "seq_app_cours", sequenceName = "seq_app_cours", initialValue = 1001, allocationSize = 1)
    @EqualsAndHashCode.Include
    private Long id;

    // Relation ManyToOne vers Matiere
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matiere_id")
    private Matiere matiere;

    // Relation ManyToOne vers Enseignant
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    // Relation ManyToOne vers Classe
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classe_id")
    private Classe classe;

    private String jourSemaine;

    private LocalTime heureDebut;

    private LocalTime heureFin;
}
