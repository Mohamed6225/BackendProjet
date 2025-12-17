package ProjetEcole.BackendProjet.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class DashboardDto extends AbstractAuditEntityDto  {
    private Long id;
    private Long totalEleves;
    private Long totalEnseignants;
    private Long totalCours;
    }