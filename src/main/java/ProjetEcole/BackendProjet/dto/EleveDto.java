package ProjetEcole.BackendProjet.dto;

import ProjetEcole.BackendProjet.ennum.Genre;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EleveDto extends AbstractAuditEntityDto {

    private Long id;

    private String numeroMatricule;

    private LocalDate dateInscription;

    private Long classeId;

    private Genre genre;

}
