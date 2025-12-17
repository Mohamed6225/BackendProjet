package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;


@Data(staticConstructor = "of")
public class EvaluationDtoList {
  private  final List<EvaluationDto> datas;

}
