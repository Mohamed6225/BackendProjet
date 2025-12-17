package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;


@Data(staticConstructor = "of")
public class EleveDtoList {
    private final List<EleveDto> datas;
}
