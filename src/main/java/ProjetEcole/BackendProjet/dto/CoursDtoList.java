package ProjetEcole.BackendProjet.dto;


import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class CoursDtoList {
    private final List<CoursDto> datas;
}
