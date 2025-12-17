package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;
@Data(staticConstructor = "of")
public class EnseignantDtoList {
    private final  List<EnseignantDto> datas;
}
