package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnseignantDto extends AbstractAuditEntityDto {

    private Long id;
    private String contact;
    private String specialite;
    private Integer heuresSemaine;
    private String nom;
    private String prenom;
}
