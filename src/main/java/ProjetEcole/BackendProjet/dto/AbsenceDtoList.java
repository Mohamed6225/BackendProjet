package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class AbsenceDtoList {
    private final List<AbsenceDto> datas;
 }
