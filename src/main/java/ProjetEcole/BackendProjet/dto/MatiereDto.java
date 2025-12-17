package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MatiereDto extends AbstractAuditEntityDto {

    private Long id;

    private String code;

    private String nom;

    private String description;

    private BigDecimal coefficient;

    private String niveau;

}
