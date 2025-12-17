package ProjetEcole.BackendProjet.dto;



import ProjetEcole.BackendProjet.ennum.TypeStatut;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.io.Serializable;
import java.time.Instant;


@Data
public abstract class AbstractAuditEntityDto implements Serializable {
    @Enumerated(EnumType.STRING)
    private TypeStatut statut = TypeStatut.ACTIF;
    private String createdBy = "SGE";
    private Instant createdDate = Instant.now();
    private String lastModifiedBy = "SGE";
    private Instant lastModifiedDate  = Instant.now();

}