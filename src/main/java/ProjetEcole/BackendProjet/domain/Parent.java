package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "parents")
public class Parent extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_parent")
    @SequenceGenerator(
            name = "seq_app_parent",
            sequenceName = "seq_app_parent",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    // --- Données ---

    private String profession;

    private String nom;

    private String prenom;

    private String telephone;
}
