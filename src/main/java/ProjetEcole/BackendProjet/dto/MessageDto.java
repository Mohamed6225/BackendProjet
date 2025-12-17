package ProjetEcole.BackendProjet.dto;

import ProjetEcole.BackendProjet.ennum.TypeMessage;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageDto extends AbstractAuditEntityDto {

    private Long id;

    private Long expediteurId;

    private Long destinataireId;

    private Long destinataireClasseId;

    private String objet;

    private String contenu;

    private TypeMessage typeMessage ;

    private Boolean lu = false;

    private LocalDateTime dateEnvoi;

    private String pieceJointeUrl;

}
