package ProjetEcole.BackendProjet.service;




import ProjetEcole.BackendProjet.api.impl.AdministrationClientImpl;
import ProjetEcole.BackendProjet.dto.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@SuppressWarnings("ALL")
@RequiredArgsConstructor
@Transactional
public class AdministrationService {


    private final AdministrationClientImpl administrationClient;

    /**
     * recuperation de la liste desAbsence.
     *
     * @return AbsenceList
     */
    public AbsenceDtoList fetchAbsence() {
        return administrationClient.fetchAbsence();
    }


    /**
     * creation des Absence.
     *
     * @param dto
     * @return AbsenceDto
     */
    public AbsenceDto createAbcence(final AbsenceDto dto) {
        return  administrationClient.createAbcence(dto);
    }

    /**
     * Update Absence.
     *
     * @param dto
     * @return AbsenceDto
     */
    public AbsenceDto updateAbsence( final AbsenceDto dto )
    {return administrationClient.updateAbsence(dto);}



    /**
     * Suppression d'un Absence.
     *
     * @param id
     * @return AbsenceDto
     */
    public AbsenceDto  deleteAbsence(final Long id) {
        return administrationClient.deleteAbsence(id);
    }




    /**
     * Récupération de la liste des élèves.
     *
     * @return EleveDtoList
     */
    public EleveDtoList fetchEleve() {
        return administrationClient.fetchEleve();
    }

    /**
     * Création d'un élève.
     *
     * @param dto données de l'élève
     * @return EleveDto créé
     */
    public EleveDto createEleve(final EleveDto dto) {
        return administrationClient.createEleve(dto);
    }

    /**
     * Mise à jour d'un élève.
     *
     * @param dto données de l'élève à mettre à jour
     * @return EleveDto mis à jour
     */
    public EleveDto updateEleve(final EleveDto dto) {
        return administrationClient.updateEleve(dto);
    }

    /**
     * Suppression (désactivation) d'un élève.
     *
     * @param id identifiant de l'élève
     * @return EleveDto désactivé
     */
    public EleveDto deleteEleve(final Long id) {
        return administrationClient.deleteEleve(id);
    }


    /**
     * Récupération de la liste des parents.
     *
     * @return ParentDtoList
     */
    public ParentDtoList fetchParent() {
        return administrationClient.fetchParent();
    }

    /**
     * Création d'un parent.
     *
     * @param dto données du parent
     * @return ParentDto créé
     */
    public ParentDto createParent(final ParentDto dto) {
        return administrationClient.createParent(dto);
    }

    /**
     * Mise à jour d'un parent.
     *
     * @param dto données du parent à mettre à jour
     * @return ParentDto mis à jour
     */
    public ParentDto updateParent(final ParentDto dto) {
        return administrationClient.updateParent(dto);
    }

    /**
     * Suppression (désactivation) d'un parent.
     *
     * @param id identifiant du parent
     * @return ParentDto désactivé
     */
    public ParentDto deleteParent(final Long id) {
        return administrationClient.deleteParent(id);
    }

    /**
     * Récupération de la liste des classes.
     *
     * @return ClasseDtoList
     */
    public ClasseDtoList fetchClasse() {
        return administrationClient.fetchClasse();
    }

    /**
     * Création d'une classe.
     *
     * @param dto données de la classe
     * @return ClasseDto créé
     */
    public ClasseDto createClasse(final ClasseDto dto) {
        return administrationClient.createClasse(dto);
    }

    /**
     * Mise à jour d'une classe.
     *
     * @param dto données de la classe à mettre à jour
     * @return ClasseDto mis à jour
     */
    public ClasseDto updateClasse(final ClasseDto dto) {
        return administrationClient.updateClasse(dto);
    }

    /**
     * Suppression (désactivation) d'une classe.
     *
     * @param id identifiant de la classe
     * @return ClasseDto désactivé
     */
    public ClasseDto deleteClasse(final Long id) {
        return administrationClient.deleteClasse(id);
    }

    /**
     * Récupération de la liste des enseignants.
     *
     * @return EnseignantDtoList
     */
    public EnseignantDtoList fetchEnseignant() {
        return administrationClient.fetchEnseignant();
    }

    /**
     * Création d'un enseignant.
     *
     * @param dto données de l'enseignant
     * @return EnseignantDto créé
     */
    public EnseignantDto createEnseignant(final EnseignantDto dto) {
        return administrationClient.createEnseignant(dto);
    }

    /**
     * Mise à jour d'un enseignant.
     *
     * @param dto données de l'enseignant à mettre à jour
     * @return EnseignantDto mis à jour
     */
    public EnseignantDto updateEnseignant(final EnseignantDto dto) {
        return administrationClient.updateEnseignant(dto);
    }

    /**
     * Suppression (désactivation) d'un enseignant.
     *
     * @param id identifiant de l'enseignant
     * @return EnseignantDto désactivé
     */
    public EnseignantDto deleteEnseignant(final Long id) {
        return administrationClient.deleteEnseignant(id);
    }

    /**
     * Récupération de la liste des matières.
     *
     * @return MatiereDtoList
     */
    public MatiereDtoList fetchMatiere() {
        return administrationClient.fetchMatiere();
    }

    /**
     * Création d'une matière.
     *
     * @param dto données de la matière
     * @return MatiereDto créé
     */
    public MatiereDto createMatiere(final MatiereDto dto) {
        return administrationClient.createMatiere(dto);
    }

    /**
     * Mise à jour d'une matière.
     *
     * @param dto données de la matière à mettre à jour
     * @return MatiereDto mis à jour
     */
    public MatiereDto updateMatiere(final MatiereDto dto) {
        return administrationClient.updateMatiere(dto);
    }

    /**
     * Suppression (désactivation) d'une matière.
     *
     * @param id identifiant de la matière
     * @return MatiereDto désactivé
     */
    public MatiereDto deleteMatiere(final Long id) {
        return administrationClient.deleteMatiere(id);
    }


    /**
     * Récupération de la liste des notes.
     *
     * @return NoteDtoList
     */
    public NoteDtoList fetchNote() {
        return administrationClient.fetchNote();
    }

    /**
     * Création d'une note.
     *
     * @param dto données de la note
     * @return NoteDto créé
     */
    public NoteDto createNote(final NoteDto dto) {
        return administrationClient.createNote(dto);
    }

    /**
     * Mise à jour d'une note.
     *
     * @param dto données de la note à mettre à jour
     * @return NoteDto mis à jour
     */
    public NoteDto updateNote(final NoteDto dto) {
        return administrationClient.updateNote(dto);
    }

    /**
     * Suppression (désactivation) d'une note.
     *
     * @param id identifiant de la note
     * @return NoteDto désactivé
     */
    public NoteDto deleteNote(final Long id) {
        return administrationClient.deleteNote(id);
    }


    /**
     * Récupération de la liste des cours.
     *
     * @return CoursDtoList
     */
    public CoursDtoList fetchCours() {
        return administrationClient.fetchCours();
    }

    /**
     * Création d'un cours.
     *
     * @param dto données du cours
     * @return CoursDto créé
     */
    public CoursDto createCours(final CoursDto dto) {
        return administrationClient.createCours(dto);
    }

    /**
     * Mise à jour d'un cours.
     *
     * @param dto données du cours à mettre à jour
     * @return CoursDto mis à jour
     */
    public CoursDto updateCours(final CoursDto dto) {
        return administrationClient.updateCours(dto);
    }

    /**
     * Suppression (désactivation) d'un cours.
     *
     * @param id identifiant du cours
     * @return CoursDto désactivé
     */
    public CoursDto deleteCours(final Long id) {
        return administrationClient.deleteCours(id);
    }


    /**
     * Récupération de la liste des bulletins.
     *
     * @return BulletinDtoList
     */
    public BulletinDtoList fetchBulletin() {
        return administrationClient.fetchBulletin();
    }

    /**
     * Création d'un bulletin.
     *
     * @param dto données du bulletin
     * @return BulletinDto créé
     */
    public BulletinDto createBulletin(final BulletinDto dto) {
        return administrationClient.createBulletin(dto);
    }

    /**
     * Mise à jour d'un bulletin.
     *
     * @param dto données du bulletin à mettre à jour
     * @return BulletinDto mis à jour
     */
    public BulletinDto updateBulletin(final BulletinDto dto) {
        return administrationClient.updateBulletin(dto);
    }

    /**
     * Suppression (désactivation) d'un bulletin.
     *
     * @param id identifiant du bulletin
     * @return BulletinDto désactivé
     */
    public BulletinDto deleteBulletin(final Long id) {
        return administrationClient.deleteBulletin(id);
    }

    /**
     * Récupération de la liste des évaluations.
     *
     * @return EvaluationDtoList
     */
    public EvaluationDtoList fetchEvaluation() {
        return administrationClient.fetchEvaluation();
    }

    /**
     * Création d'une évaluation.
     *
     * @param dto données de l'évaluation
     * @return EvaluationDto créé
     */
    public EvaluationDto createEvaluation(final EvaluationDto dto) {
        return administrationClient.createEvaluation(dto);
    }

    /**
     * Mise à jour d'une évaluation.
     *
     * @param dto données de l'évaluation à mettre à jour
     * @return EvaluationDto mis à jour
     */
    public EvaluationDto updateEvaluation(final EvaluationDto dto) {
        return administrationClient.updateEvaluation(dto);
    }

    /**
     * Suppression (désactivation) d'une évaluation.
     *
     * @param id identifiant de l'évaluation
     * @return EvaluationDto désactivé
     */
    public EvaluationDto deleteEvaluation(final Long id) {
        return administrationClient.deleteEvaluation(id);
    }


    /**
     * Récupération de la liste des Statistique.
     *
     * @return DashboardDtoList
     **/
    public DashboardDtoList getDashboard()
    {  return administrationClient.getDashboard();
    }

}
