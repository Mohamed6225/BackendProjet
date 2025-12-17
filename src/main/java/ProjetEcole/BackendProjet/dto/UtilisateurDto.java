package ProjetEcole.BackendProjet.dto;


import ProjetEcole.BackendProjet.ennum.Genre;
import ProjetEcole.BackendProjet.ennum.Role;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class UtilisateurDto extends  AbstractAuditEntityDto {

    private Long id;
    private String email;
    private String motDePasseHash;
    private Role role;
    private String nom;
    private String prenom;
    private String telephone;
    private String adresse;
    private LocalDate dateNaissance;
    private Genre genre;
    private String photoUrl;



}
