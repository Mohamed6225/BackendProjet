package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NoteDto extends AbstractAuditEntityDto {

    private Long id;
    private Long eleveId;
    private Long evaluationId;
    private BigDecimal note;
    private String appreciation;
    private LocalDateTime dateSaisie;

}
