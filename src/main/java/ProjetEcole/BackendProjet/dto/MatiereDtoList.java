package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;


@Data(staticConstructor = "of")
public class MatiereDtoList {
    private final  List<MatiereDto> datas;
}
