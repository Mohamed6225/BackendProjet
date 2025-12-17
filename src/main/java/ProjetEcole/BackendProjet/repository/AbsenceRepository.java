package ProjetEcole.BackendProjet.repository;

import ProjetEcole.BackendProjet.domain.Absence;
import ProjetEcole.BackendProjet.ennum.TypeStatut;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;


public interface AbsenceRepository   extends AbstractRepository <Absence, Long> {

}
