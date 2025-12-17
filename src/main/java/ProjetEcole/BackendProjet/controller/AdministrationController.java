package ProjetEcole.BackendProjet.controller;


import ProjetEcole.BackendProjet.dto.*;
import ProjetEcole.BackendProjet.service.AdministrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/sge/")
@SuppressWarnings("ALL")
public class AdministrationController {

    private final AdministrationService administrationService;





    /**
     * Récupération de la liste des Statistique.
     *
     * @return DashboardDtoList
     **/
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDtoList> getDashboard() {
        return new ResponseEntity<>(administrationService.getDashboard(), HttpStatus.OK);
    }


    /**
     * Liste de Abcense.
     *
     * @return AbcenseList
     */
    @GetMapping("/absences")
    public ResponseEntity<AbsenceDtoList> fetchAbsence() {
        return new ResponseEntity<>(administrationService.fetchAbsence(), HttpStatus.OK);
    }


    /**
     * creation des Absence.
     *
     * @param dto
     * @return AbsenceDto
     */
    @PostMapping("/absences")
    public ResponseEntity<AbsenceDto> createAbsence(@RequestBody @Validated final AbsenceDto dto) {
        return new ResponseEntity<>(administrationService.createAbcence(dto), HttpStatus.OK);
    }

    /**
     * Update d'un Absence.
     *
     * @param dto
     * @return AbsenceDto
     */
    @PutMapping("/absences")
    public ResponseEntity<AbsenceDto> updateAbsence(@RequestBody @Validated final AbsenceDto dto) {
        return new ResponseEntity<>(administrationService.updateAbsence(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'un absence.
     *
     * @param id
     * @return absenceDto
     */
    @DeleteMapping("/absences/{id}")
    public ResponseEntity<AbsenceDto> deleteAbsence(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteAbsence(id), HttpStatus.OK);
    }


    /**
     * Liste des élèves.
     *
     * @return EleveDtoList
     */
    @GetMapping("/eleves")
    public ResponseEntity<EleveDtoList> fetchEleve() {
        return new ResponseEntity<>(administrationService.fetchEleve(), HttpStatus.OK);
    }

    /**
     * Création d'un élève.
     *
     * @param dto
     * @return EleveDto
     */
    @PostMapping("/eleves")
    public ResponseEntity<EleveDto> createEleve(@RequestBody @Validated final EleveDto dto) {
        return new ResponseEntity<>(administrationService.createEleve(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'un élève.
     *
     * @param dto
     * @return EleveDto
     */
    @PutMapping("/eleves/{id}")
    public ResponseEntity<EleveDto> updateEleve(@RequestBody @Validated final EleveDto dto) {
        return new ResponseEntity<>(administrationService.updateEleve(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'un élève.
     *
     * @param id
     * @return EleveDto
     */
    @DeleteMapping("/eleves/{id}")
    public ResponseEntity<EleveDto> deleteEleve(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteEleve(id), HttpStatus.OK);
    }


    /**
     * Liste des parents.
     *
     * @return ParentDtoList
     */
    @GetMapping("/parents")
    public ResponseEntity<ParentDtoList> fetchParent() {
        return new ResponseEntity<>(administrationService.fetchParent(), HttpStatus.OK);
    }

    /**
     * Création d'un parent.
     *
     * @param dto
     * @return ParentDto
     */
    @PostMapping("/parents")
    public ResponseEntity<ParentDto> createParent(@RequestBody @Validated final ParentDto dto) {
        return new ResponseEntity<>(administrationService.createParent(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'un parent.
     *
     * @param dto
     * @return ParentDto
     */
    @PutMapping("/parents/{id}")
    public ResponseEntity<ParentDto> updateParent(@RequestBody @Validated final ParentDto dto) {
        return new ResponseEntity<>(administrationService.updateParent(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'un parent.
     *
     * @param id
     * @return ParentDto
     */
    @DeleteMapping("/parents/{id}")
    public ResponseEntity<ParentDto> deleteParent(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteParent(id), HttpStatus.OK);
    }


    /**
     * Liste des classes.
     *
     * @return ClasseDtoList
     */
    @GetMapping("/classes")
    public ResponseEntity<ClasseDtoList> fetchClasse() {
        return new ResponseEntity<>(administrationService.fetchClasse(), HttpStatus.OK);
    }

    /**
     * Création d'une classe.
     *
     * @param dto
     * @return ClasseDto
     */
    @PostMapping("/classes")
    public ResponseEntity<ClasseDto> createClasse(@RequestBody @Validated final ClasseDto dto) {
        return new ResponseEntity<>(administrationService.createClasse(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'une classe.
     *
     * @param dto
     * @return ClasseDto
     */
    @PutMapping("/classes/{id}")
    public ResponseEntity<ClasseDto> updateClasse(@RequestBody @Validated final ClasseDto dto) {
        return new ResponseEntity<>(administrationService.updateClasse(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'une classe.
     *
     * @param id
     * @return ClasseDto
     */
    @DeleteMapping("/classes/{id}")
    public ResponseEntity<ClasseDto> deleteClasse(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteClasse(id), HttpStatus.OK);
    }

    /**
     * Liste des enseignants.
     *
     * @return EnseignantDtoList
     */
    @GetMapping("/enseignants")
    public ResponseEntity<EnseignantDtoList> fetchEnseignant() {
        return new ResponseEntity<>(administrationService.fetchEnseignant(), HttpStatus.OK);
    }

    /**
     * Création d'un enseignant.
     *
     * @param dto
     * @return EnseignantDto
     */
    @PostMapping("/enseignants")
    public ResponseEntity<EnseignantDto> createEnseignant(@RequestBody @Validated final EnseignantDto dto) {
        return new ResponseEntity<>(administrationService.createEnseignant(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'un enseignant.
     *
     * @param dto
     * @return EnseignantDto
     */
    @PutMapping("/enseignants/{id}")
    public ResponseEntity<EnseignantDto> updateEnseignant(@RequestBody @Validated final EnseignantDto dto) {
        return new ResponseEntity<>(administrationService.updateEnseignant(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'un enseignant.
     *
     * @param id
     * @return EnseignantDto
     */
    @DeleteMapping("/enseignants/{id}")
    public ResponseEntity<EnseignantDto> deleteEnseignant(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteEnseignant(id), HttpStatus.OK);
    }


    /**
     * Liste des matières.
     *
     * @return MatiereDtoList
     */
    @GetMapping("/matieres")
    public ResponseEntity<MatiereDtoList> fetchMatiere() {
        return new ResponseEntity<>(administrationService.fetchMatiere(), HttpStatus.OK);
    }

    /**
     * Création d'une matière.
     *
     * @param dto
     * @return MatiereDto
     */
    @PostMapping("/matieres")
    public ResponseEntity<MatiereDto> createMatiere(@RequestBody @Validated final MatiereDto dto) {
        return new ResponseEntity<>(administrationService.createMatiere(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'une matière.
     *
     * @param dto
     * @return MatiereDto
     */
    @PutMapping("/matieres/{id}")
    public ResponseEntity<MatiereDto> updateMatiere(@RequestBody @Validated final MatiereDto dto) {
        return new ResponseEntity<>(administrationService.updateMatiere(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'une matière.
     *
     * @param id
     * @return MatiereDto
     */
    @DeleteMapping("/matieres/{id}")
    public ResponseEntity<MatiereDto> deleteMatiere(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteMatiere(id), HttpStatus.OK);
    }


    /**
     * Liste des notes.
     *
     * @return NoteDtoList
     */
    @GetMapping("/notes")
    public ResponseEntity<NoteDtoList> fetchNote() {
        return new ResponseEntity<>(administrationService.fetchNote(), HttpStatus.OK);
    }

    /**
     * Création d'une note.
     *
     * @param dto
     * @return NoteDto
     */
    @PostMapping("/notes")
    public ResponseEntity<NoteDto> createNote(@RequestBody @Validated final NoteDto dto) {
        return new ResponseEntity<>(administrationService.createNote(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'une note.
     *
     * @param dto
     * @return NoteDto
     */
    @PutMapping("/notes/{id}")
    public ResponseEntity<NoteDto> updateNote(@RequestBody @Validated final NoteDto dto) {
        return new ResponseEntity<>(administrationService.updateNote(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression d'une note.
     *
     * @param id
     * @return NoteDto
     */
    @DeleteMapping("/notes/{id}")
    public ResponseEntity<NoteDto> deleteNote(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteNote(id), HttpStatus.OK);
    }


    /**
     * Liste des cours.
     *
     * @return CoursDtoList
     */
    @GetMapping("/cours")
    public ResponseEntity<CoursDtoList> fetchCours() {
        return new ResponseEntity<>(administrationService.fetchCours(), HttpStatus.OK);
    }

    /**
     * Création d'un cours.
     *
     * @param dto données du cours
     * @return CoursDto créé
     */
    @PostMapping("/cours")
    public ResponseEntity<CoursDto> createCours(@RequestBody @Validated final CoursDto dto) {
        return new ResponseEntity<>(administrationService.createCours(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'un cours.
     *
     * @param dto données du cours à mettre à jour
     * @return CoursDto mis à jour
     */
    @PutMapping("/cours/{id}")
    public ResponseEntity<CoursDto> updateCours(@RequestBody @Validated final CoursDto dto) {
        return new ResponseEntity<>(administrationService.updateCours(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression (désactivation) d'un cours.
     *
     * @param id identifiant du cours
     * @return CoursDto désactivé
     */
    @DeleteMapping("/cours/{id}")
    public ResponseEntity<CoursDto> deleteCours(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteCours(id), HttpStatus.OK);
    }


    /**
     * Liste des bulletins.
     *
     * @return BulletinDtoList
     */
    @GetMapping("/bulletins")
    public ResponseEntity<BulletinDtoList> fetchBulletins() {
        return new ResponseEntity<>(administrationService.fetchBulletin(), HttpStatus.OK);
    }

    /**
     * Création d'un bulletin.
     *
     * @param dto données du bulletin
     * @return BulletinDto créé
     */
    @PostMapping("/bulletins")
    public ResponseEntity<BulletinDto> createBulletin(@RequestBody @Validated final BulletinDto dto) {
        return new ResponseEntity<>(administrationService.createBulletin(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'un bulletin.
     *
     * @param dto données du bulletin à mettre à jour
     * @return BulletinDto mis à jour
     */
    @PutMapping("/bulletins/{id}")
    public ResponseEntity<BulletinDto> updateBulletin(@RequestBody @Validated final BulletinDto dto) {
        return new ResponseEntity<>(administrationService.updateBulletin(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression (désactivation) d'un bulletin.
     *
     * @param id identifiant du bulletin
     * @return BulletinDto désactivé
     */
    @DeleteMapping("/bulletins/{id}")
    public ResponseEntity<BulletinDto> deleteBulletin(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteBulletin(id), HttpStatus.OK);
    }


    /**
     * Liste des évaluations.
     *
     * @return EvaluationDtoList
     */
    @GetMapping("/evaluations")
    public ResponseEntity<EvaluationDtoList> fetchEvaluations() {
        return new ResponseEntity<>(administrationService.fetchEvaluation(), HttpStatus.OK);
    }

    /**
     * Création d'une évaluation.
     *
     * @param dto données de l'évaluation
     * @return EvaluationDto créé
     */
    @PostMapping("/evaluations")
    public ResponseEntity<EvaluationDto> createEvaluation(@RequestBody @Validated final EvaluationDto dto) {
        return new ResponseEntity<>(administrationService.createEvaluation(dto), HttpStatus.OK);
    }

    /**
     * Mise à jour d'une évaluation.
     *
     * @param dto données de l'évaluation à mettre à jour
     * @return EvaluationDto mis à jour
     */
    @PutMapping("/evaluations/{id}")
    public ResponseEntity<EvaluationDto> updateEvaluation(@RequestBody @Validated final EvaluationDto dto) {
        return new ResponseEntity<>(administrationService.updateEvaluation(dto), HttpStatus.CREATED);
    }

    /**
     * Suppression (désactivation) d'une évaluation.
     *
     * @param id identifiant de l'évaluation
     * @return EvaluationDto désactivé
     */
    @DeleteMapping("/evaluations/{id}")
    public ResponseEntity<EvaluationDto> deleteEvaluation(@PathVariable final Long id) {
        return new ResponseEntity<>(administrationService.deleteEvaluation(id), HttpStatus.OK);
    }


}
