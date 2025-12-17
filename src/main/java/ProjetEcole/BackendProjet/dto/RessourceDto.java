package ProjetEcole.BackendProjet.dto;

import ProjetEcole.BackendProjet.ennum.TypeRessource;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RessourceDto extends AbstractAuditEntityDto {

    private Long id;
    private String titre;
    private String description;
    private String url;
    private Long matiereId;
    private Long classeId;
    private TypeRessource typeRessource;
}
