package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationDto extends AbstractAuditEntityDto {

    private Long id;
    private Long matierId;
    private Long enseignantId;
    private String typeEvaluation;
    private String titre;
    private String description;
    private BigDecimal coefficient;
    private BigDecimal noteMax;

}
