package ProjetEcole.BackendProjet.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class EtablissementDto  extends AbstractAuditEntityDto {
    private Long id;
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private Integer nombreEleves;
    private Integer nombreEnseignants;
    private Integer nombreClasses;
    private LocalDateTime dateCreation;


}