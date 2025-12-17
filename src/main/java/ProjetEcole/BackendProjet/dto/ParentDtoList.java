package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class ParentDtoList {
    private final List<ParentDto> datas;
}
