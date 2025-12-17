package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of ")
public class RessourceDtoList {
    private  final  List<RessourceDto> ressourceDtoList;
}
