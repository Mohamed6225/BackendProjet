package ProjetEcole.BackendProjet.dto;

import lombok.Data;

import java.util.List;

@Data(staticConstructor = "of")
public class DashboardDtoList {
    private final List<DashboardDto> datas;
}
