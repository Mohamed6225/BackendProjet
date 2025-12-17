package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class UtilisateurDtoList {
    private final List <UtilisateurDto> datas;
}
