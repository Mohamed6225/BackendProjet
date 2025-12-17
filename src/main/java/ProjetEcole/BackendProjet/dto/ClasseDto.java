package ProjetEcole.BackendProjet.dto;

import ProjetEcole.BackendProjet.ennum.Niveau;
import ProjetEcole.BackendProjet.ennum.Section;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClasseDto extends AbstractAuditEntityDto {

    private Long id;
    private Niveau niveau;
    private Section section;
    private Integer capaciteMax;
    private String salle;

}
