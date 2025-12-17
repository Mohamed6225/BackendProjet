package ProjetEcole.BackendProjet.dto;


import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class ClasseDtoList {
    private  final  List<ClasseDto> datas;
}
