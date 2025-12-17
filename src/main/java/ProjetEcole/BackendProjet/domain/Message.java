package ProjetEcole.BackendProjet.domain;

import ProjetEcole.BackendProjet.ennum.TypeMessage;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "messages")
public class Message extends AbstractAuditEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_app_message")
    @SequenceGenerator(
            name = "seq_app_message",
            sequenceName = "seq_app_message",
            initialValue = 1001,
            allocationSize = 1
    )
    @EqualsAndHashCode.Include
    private Long id;

    // --- Relations ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expediteur_id", nullable = false)
    private Utilisateur expediteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destinataire_id")
    private Utilisateur destinataire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destinataire_classe_id")
    private Classe destinataireClasse;

    // --- Données ---

    private String objet;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    @Enumerated(EnumType.STRING)
    private TypeMessage typeMessage;

    private Boolean lu = false;

    private LocalDateTime dateEnvoi;

    private String pieceJointeUrl;


}
