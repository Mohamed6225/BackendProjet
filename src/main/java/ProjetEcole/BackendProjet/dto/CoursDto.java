package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CoursDto extends AbstractAuditEntityDto {

    private Long id;
    private Long matiereId;
    private Long enseignantId;
    private Long classeId;
    private String jourSemaine;
    private LocalTime heureDebut;
    private LocalTime heureFin;


}
