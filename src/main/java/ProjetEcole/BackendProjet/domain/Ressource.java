package ProjetEcole.BackendProjet.domain;

import ProjetEcole.BackendProjet.ennum.TypeRessource;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "ressources")
public class Ressource  extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_ressource")
    @SequenceGenerator(name = "seq_app_ressource", sequenceName = "seq_app_ressource", initialValue = 1001, allocationSize = 1)
    @EqualsAndHashCode.Include
    private Long id;
    private String titre;
    private String description;
    private String url;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matiere_id")
    private Matiere matiere;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "classe_id")
    private Classe classe;

    @Enumerated(EnumType.STRING)
    private TypeRessource typeRessource;
}
