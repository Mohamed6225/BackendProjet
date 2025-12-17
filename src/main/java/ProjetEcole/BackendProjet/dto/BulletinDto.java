package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BulletinDto extends AbstractAuditEntityDto {

    private Long id;
    private Long eleveId;
    private String periode;
    private Double moyenneGenerale;
    private Integer rangClasse;
    private String appreciationGenerale;
}
