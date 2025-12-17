package ProjetEcole.BackendProjet.api;

import ProjetEcole.BackendProjet.dto.*;


@SuppressWarnings("ALL")
public interface AdministrationClient {



    /**
     * recuperation de la liste des Absence.
     *
     * @return AbsenceList
     */
    AbsenceDtoList fetchAbsence();

    /**
     * Création d'une absence.
     *
     * @param dto données de l'absence
     * @return AbsenceDto créée
     */
    AbsenceDto createAbcence(AbsenceDto dto);

    /**
     * Mise à jour d'une absence.
     *
     * @param dto données de l'absence à mettre à jour
     * @return AbsenceDto mis à jour
     */
    AbsenceDto updateAbsence(AbsenceDto dto);

    /**
     * Suppression (désactivation) d'une absence.
     *
     * @param id identifiant de l'absence
     * @return AbsenceDto désactivée
     */
    AbsenceDto deleteAbsence(Long id);

    /**
     * Récupération de la liste des élèves.
     *
     * @return EleveDtoList contenant tous les élèves actifs
     */
    EleveDtoList fetchEleve();

    /**
     * Création d'un élève.
     *
     * @param dto données de l'élève à créer
     * @return EleveDto créé
     */
    EleveDto createEleve(EleveDto dto);

    /**
     * Mise à jour d'un élève.
     *
     * @param dto données de l'élève à mettre à jour
     * @return EleveDto mis à jour
     */
    EleveDto updateEleve(EleveDto dto);

    /**
     * Suppression (désactivation) d'un élève.
     *
     * @param id identifiant de l'élève
     * @return EleveDto désactivé
     */
    EleveDto deleteEleve(Long id);



    /**
     * Récupération de la liste des parents.
     *
     * @return ParentDtoList contenant tous les parents actifs
     */
    ParentDtoList fetchParent();

    /**
     * Création d'un parent.
     *
     * @param dto données du parent à créer
     * @return ParentDto créé
     */
    ParentDto createParent(ParentDto dto);

    /**
     * Mise à jour d'un parent.
     *
     * @param dto données du parent à mettre à jour
     * @return ParentDto mis à jour
     */
    ParentDto updateParent(ParentDto dto);

    /**
     * Suppression (désactivation) d'un parent.
     *
     * @param id identifiant du parent
     * @return ParentDto désactivé
     */
    ParentDto deleteParent(Long id);

    /**
     * Récupération de la liste des classes.
     *
     * @return ClasseDtoList contenant toutes les classes actives
     */
    ClasseDtoList fetchClasse();

    /**
     * Création d'une classe.
     *
     * @param dto données de la classe à créer
     * @return ClasseDto créé
     */
    ClasseDto createClasse(ClasseDto dto);

    /**
     * Mise à jour d'une classe.
     *
     * @param dto données de la classe à mettre à jour
     * @return ClasseDto mis à jour
     */
    ClasseDto updateClasse(ClasseDto dto);

    /**
     * Suppression (désactivation) d'une classe.
     *
     * @param id identifiant de la classe
     * @return ClasseDto désactivé
     */
    ClasseDto deleteClasse(Long id);


    /**
     * Récupération de la liste des enseignants.
     *
     * @return EnseignantDtoList contenant tous les enseignants actifs
     */
    EnseignantDtoList fetchEnseignant();

    /**
     * Création d'un enseignant.
     *
     * @param dto données de l'enseignant à créer
     * @return EnseignantDto créé
     */
    EnseignantDto createEnseignant(EnseignantDto dto);

    /**
     * Mise à jour d'un enseignant.
     *
     * @param dto données de l'enseignant à mettre à jour
     * @return EnseignantDto mis à jour
     */
    EnseignantDto updateEnseignant(EnseignantDto dto);

    /**
     * Suppression (désactivation) d'un enseignant.
     *
     * @param id identifiant de l'enseignant
     * @return EnseignantDto désactivé
     */
    EnseignantDto deleteEnseignant(Long id);

    /**
     * Récupération de la liste des matières.
     *
     * @return MatiereDtoList contenant toutes les matières actives
     */
    MatiereDtoList fetchMatiere();

    /**
     * Création d'une matière.
     *
     * @param dto données de la matière à créer
     * @return MatiereDto créé
     */
    MatiereDto createMatiere(MatiereDto dto);

    /**
     * Mise à jour d'une matière.
     *
     * @param dto données de la matière à mettre à jour
     * @return MatiereDto mis à jour
     */
    MatiereDto updateMatiere(MatiereDto dto);

    /**
     * Suppression (désactivation) d'une matière.
     *
     * @param id identifiant de la matière
     * @return MatiereDto désactivé
     */
    MatiereDto deleteMatiere(Long id);

    /**
     * Récupération de la liste des notes.
     *
     * @return NoteDtoList contenant toutes les notes actives
     */
    NoteDtoList fetchNote();

    /**
     * Création d'une note.
     *
     * @param dto données de la note à créer
     * @return NoteDto créé
     */
    NoteDto createNote(NoteDto dto);

    /**
     * Mise à jour d'une note.
     *
     * @param dto données de la note à mettre à jour
     * @return NoteDto mis à jour
     */
    NoteDto updateNote(NoteDto dto);

    /**
     * Suppression (désactivation) d'une note.
     *
     * @param id identifiant de la note
     * @return NoteDto désactivé
     */
    NoteDto deleteNote(Long id);




    /**
     * Récupération de la liste des cours.
     *
     * @return CoursDtoList contenant tous les cours actifs
     */
    CoursDtoList fetchCours();

    /**
     * Création d'un cours.
     *
     * @param dto données du cours à créer
     * @return CoursDto créé
     */
    CoursDto createCours(CoursDto dto);

    /**
     * Mise à jour d'un cours.
     *
     * @param dto données du cours à mettre à jour
     * @return CoursDto mis à jour
     */
    CoursDto updateCours(CoursDto dto);

    /**
     * Suppression (désactivation) d'un cours.
     *
     * @param id identifiant du cours
     * @return CoursDto désactivé
     */
    CoursDto deleteCours(Long id);



    /**
     * Récupération de la liste des bulletins.
     *
     * @return BulletinDtoList contenant tous les bulletins actifs
     */
    BulletinDtoList fetchBulletin();

    /**
     * Création d'un bulletin.
     *
     * @param dto données du bulletin à créer
     * @return BulletinDto créé
     */
    BulletinDto createBulletin(BulletinDto dto);

    /**
     * Mise à jour d'un bulletin.
     *
     * @param dto données du bulletin à mettre à jour
     * @return BulletinDto mis à jour
     */
    BulletinDto updateBulletin(BulletinDto dto);

    /**
     * Suppression (désactivation) d'un bulletin.
     *
     * @param id identifiant du bulletin
     * @return BulletinDto désactivé
     */
    BulletinDto deleteBulletin(Long id);



    /**
     * Récupération de la liste des évaluations.
     *
     * @return EvaluationDtoList contenant toutes les évaluations actives
     */
    EvaluationDtoList fetchEvaluation();

    /**
     * Création d'une évaluation.
     *
     * @param dto données de l'évaluation à créer
     * @return EvaluationDto créé
     */
    EvaluationDto createEvaluation(EvaluationDto dto);

    /**
     * Mise à jour d'une évaluation.
     *
     * @param dto données de l'évaluation à mettre à jour
     * @return EvaluationDto mis à jour
     */
    EvaluationDto updateEvaluation(EvaluationDto dto);

    /**
     * Suppression (désactivation) d'une évaluation.
     *
     * @param id identifiant de l'évaluation
     * @return EvaluationDto désactivé
     */
    EvaluationDto deleteEvaluation(Long id);



    /**
     * Récupération de la liste des Statistique.
     *
     * @return DashboardDtoList
     **/
    DashboardDtoList getDashboard();
}
