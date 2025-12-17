package ProjetEcole.BackendProjet.dto;

import ProjetEcole.BackendProjet.ennum.MotifAbsence;
import ProjetEcole.BackendProjet.ennum.Seance;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AbsenceDto extends AbstractAuditEntityDto {

    private Long id;
    private Long utilisateurId;
    private LocalDate dateAbsence;
    private Seance seance;
    private MotifAbsence  motifAbsence;

}
