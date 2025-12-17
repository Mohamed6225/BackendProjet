package ProjetEcole.BackendProjet.repository;

import ProjetEcole.BackendProjet.ennum.TypeStatut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;


@NoRepositoryBean
public interface AbstractRepository<T, ID> extends JpaRepository<T, ID>, JpaSpecificationExecutor<T> {


    /**
     * Récupération de la liste des éléments non-supprimer.
     *
     * @param statut
     * @return la liste obtenue
     */
    List<T> findAllByStatut(TypeStatut statut);
}
