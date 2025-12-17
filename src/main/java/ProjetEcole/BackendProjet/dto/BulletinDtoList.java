package ProjetEcole.BackendProjet.dto;


import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class BulletinDtoList {
    private  final List<BulletinDto> datas;


}
