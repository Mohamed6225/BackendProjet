package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;


@Data(staticConstructor = "of")
public class NoteDtoList {
    private  final List<NoteDto> datas;
}
