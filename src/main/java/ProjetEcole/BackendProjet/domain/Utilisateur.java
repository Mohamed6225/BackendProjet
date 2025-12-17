package ProjetEcole.BackendProjet.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "utilisateurs")
public class Utilisateur  extends AbstractAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_utilisateur")
    @SequenceGenerator(
            name = "seq_app_utilisateur",
            sequenceName = "seq_app_utilisateur",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;

    private String role;

    private String nom;

    private String prenom;

    private String telephone;

    private String adresse;

    private LocalDate dateNaissance;

    private String genre;

    private String photoUrl;

}
