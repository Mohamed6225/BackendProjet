package ProjetEcole.BackendProjet.api.impl;

import ProjetEcole.BackendProjet.api.AdministrationClient;
import ProjetEcole.BackendProjet.domain.*;
import ProjetEcole.BackendProjet.dto.*;
import ProjetEcole.BackendProjet.ennum.TypeStatut;
import ProjetEcole.BackendProjet.repository.*;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdministrationClientImpl implements AdministrationClient {

    private final ModelMapper mapper;
    private final AbsenceRepository absenceRepository;
    private final EleveRepository eleveRepository;
    private final  ParentRepository parentRepository;
    private final EnseignantRepository enseignantRepository;
    private final  ClasseRepository classeRepository;
    private final MatiereRepository matiereRepository;
    private final NoteRepository noteRepository;
    private final CoursRepository coursRepository;
    private final BulletinRepository  bulletinRepository;
    private final EvaluationRepository evaluationRepository;
    private final DashboardRepository dashboardRepository;

    /**
     * Récupération de la liste des absences.
     *
     * @return AbsenceDtoList
     */
    @Override
    public AbsenceDtoList fetchAbsence() {
        List<AbsenceDto> absenceDtos = absenceRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(a -> mapper.map(a, AbsenceDto.class))
                .collect(Collectors.toList());

        return AbsenceDtoList.of(absenceDtos);
    }

    /**
     * Création d'une absence.
     *
     * @param dto données de l'absence
     * @return AbsenceDto créée
     */
    @Override
    public AbsenceDto createAbcence(final AbsenceDto dto) {
        Absence absence = mapper.map(dto, Absence.class);
        absence = absenceRepository.save(absence);
        return mapper.map(absence, AbsenceDto.class);
    }

    /**
     * Mise à jour d'une absence.
     *
     * @param dto données de l'absence à mettre à jour
     * @return AbsenceDto mis à jour
     */
    @Override
    public AbsenceDto updateAbsence(final AbsenceDto dto) {
        Absence absence = mapper.map(dto, Absence.class);
        absence = absenceRepository.save(absence);
        return mapper.map(absence, AbsenceDto.class);
    }

    /**
     * Suppression (désactivation) d'une absence.
     *
     * @param id identifiant de l'absence
     * @return AbsenceDto désactivée
     */
    @Override
    public AbsenceDto deleteAbsence(final Long id) {
        Absence absence = absenceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucune absence avec l'id " + id + " trouvée"
                ));
        absence.setStatut(TypeStatut.INACTIF);
        absence = absenceRepository.save(absence);

        return mapper.map(absence, AbsenceDto.class);
    }




    /**
     * Récupération de la liste des élèves.
     *
     * @return EleveDtoList contenant tous les élèves actifs
     */
    @Override
    public EleveDtoList fetchEleve() {
        List<EleveDto> eleveDtos = eleveRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(e -> mapper.map(e, EleveDto.class))
                .collect(Collectors.toList());

        return EleveDtoList.of(eleveDtos);
    }

    /**
     * Création d'un élève.
     *
     * @param dto données de l'élève à créer
     * @return EleveDto créé
     */
    @Override
    public EleveDto createEleve(final EleveDto dto) {
        Eleve eleve = mapper.map(dto, Eleve.class);

        // Associer la classe si un classeId est fourni
        if (dto.getClasseId() != null) {
            Classe classe = classeRepository.findById(dto.getClasseId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Aucune classe avec l'id " + dto.getClasseId() + " trouvée"
                    ));
            eleve.setClasse(classe);
        }

        eleve = eleveRepository.save(eleve);
        return mapper.map(eleve, EleveDto.class);
    }

    /**
     * Mise à jour d'un élève.
     *
     * @param dto données de l'élève à mettre à jour
     * @return EleveDto mis à jour
     */
    @Override
    public EleveDto updateEleve(final EleveDto dto) {
        Eleve eleve = eleveRepository.findById(dto.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun élève avec l'id " + dto.getId() + " trouvé"
                ));

        // Mettre à jour les champs simples
        eleve.setNumeroMatricule(dto.getNumeroMatricule());
        eleve.setDateInscription(dto.getDateInscription());
        eleve.setGenre(dto.getGenre());

        // Associer la classe si classeId est fourni
        if (dto.getClasseId() != null) {
            Classe classe = classeRepository.findById(dto.getClasseId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Aucune classe avec l'id " + dto.getClasseId() + " trouvée"
                    ));
            eleve.setClasse(classe);
        } else {
            eleve.setClasse(null); // désaffecter la classe si null
        }

        eleve = eleveRepository.save(eleve);
        return mapper.map(eleve, EleveDto.class);
    }

    /**
     * Suppression (désactivation) d'un élève.
     *
     * @param id identifiant de l'élève
     * @return EleveDto désactivé
     */
    @Override
    public EleveDto deleteEleve(final Long id) {
        Eleve eleve = eleveRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun élève avec l'id " + id + " trouvé"
                ));
        eleve.setStatut(TypeStatut.INACTIF);
        eleve = eleveRepository.save(eleve);

        return mapper.map(eleve, EleveDto.class);
    }


    /**
     * Récupération de la liste des parents.
     *
     * @return ParentDtoList contenant tous les parents actifs
     */
    @Override
    public ParentDtoList fetchParent() {
        List<ParentDto> parentDtos = parentRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(p -> mapper.map(p, ParentDto.class))
                .collect(Collectors.toList());

        return ParentDtoList.of(parentDtos);
    }

    /**
     * Création d'un parent.
     *
     * @param dto données du parent à créer
     * @return ParentDto créé
     */
    @Override
    public ParentDto createParent(final ParentDto dto) {
        Parent parent = mapper.map(dto, Parent.class);
        parent = parentRepository.save(parent);
        return mapper.map(parent, ParentDto.class);
    }

    /**
     * Mise à jour d'un parent.
     *
     * @param dto données du parent à mettre à jour
     * @return ParentDto mis à jour
     */
    @Override
    public ParentDto updateParent(final ParentDto dto) {
        Parent parent = mapper.map(dto, Parent.class);
        parent = parentRepository.save(parent);
        return mapper.map(parent, ParentDto.class);
    }

    /**
     * Suppression (désactivation) d'un parent.
     *
     * @param id identifiant du parent
     * @return ParentDto désactivé
     */
    @Override
    public ParentDto deleteParent(final Long id) {
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun parent avec l'id " + id + " trouvé"
                ));
        parent.setStatut(TypeStatut.INACTIF);
        parent = parentRepository.save(parent);

        return mapper.map(parent, ParentDto.class);
    }


    /**
     * Récupération de la liste des classes.
     *
     * @return ClasseDtoList contenant toutes les classes actives
     */
    @Override
    public ClasseDtoList fetchClasse() {
        List<ClasseDto> classeDtos = classeRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(c -> mapper.map(c, ClasseDto.class))
                .collect(Collectors.toList());

        return ClasseDtoList.of(classeDtos);
    }

    /**
     * Création d'une classe.
     *
     * @param dto données de la classe à créer
     * @return ClasseDto créé
     */
    @Override
    public ClasseDto createClasse(final ClasseDto dto) {
        Classe classe = mapper.map(dto, Classe.class);
        classe = classeRepository.save(classe);
        return mapper.map(classe, ClasseDto.class);
    }

    /**
     * Mise à jour d'une classe.
     *
     * @param dto données de la classe à mettre à jour
     * @return ClasseDto mis à jour
     */
    @Override
    public ClasseDto updateClasse(final ClasseDto dto) {
        Classe classe = mapper.map(dto, Classe.class);
        classe = classeRepository.save(classe);
        return mapper.map(classe, ClasseDto.class);
    }

    /**
     * Suppression (désactivation) d'une classe.
     *
     * @param id identifiant de la classe
     * @return ClasseDto désactivé
     */
    @Override
    public ClasseDto deleteClasse(final Long id) {
        Classe classe = classeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucune classe avec l'id " + id + " trouvée"
                ));
        classe.setStatut(TypeStatut.INACTIF);
        classe = classeRepository.save(classe);

        return mapper.map(classe, ClasseDto.class);
    }


    /**
     * Récupération de la liste des enseignants.
     *
     * @return EnseignantDtoList contenant tous les enseignants actifs
     */
    @Override
    public EnseignantDtoList fetchEnseignant() {
        List<EnseignantDto> enseignantDtos = enseignantRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(e -> mapper.map(e, EnseignantDto.class))
                .collect(Collectors.toList());

        return EnseignantDtoList.of(enseignantDtos);
    }

    /**
     * Création d'un enseignant.
     *
     * @param dto données de l'enseignant à créer
     * @return EnseignantDto créé
     */
    @Override
    public EnseignantDto createEnseignant(final EnseignantDto dto) {
        Enseignant enseignant = mapper.map(dto, Enseignant.class);
        enseignant = enseignantRepository.save(enseignant);
        return mapper.map(enseignant, EnseignantDto.class);
    }

    /**
     * Mise à jour d'un enseignant.
     *
     * @param dto données de l'enseignant à mettre à jour
     * @return EnseignantDto mis à jour
     */
    @Override
    public EnseignantDto updateEnseignant(final EnseignantDto dto) {
        Enseignant enseignant = mapper.map(dto, Enseignant.class);
        enseignant = enseignantRepository.save(enseignant);
        return mapper.map(enseignant, EnseignantDto.class);
    }

    /**
     * Suppression (désactivation) d'un enseignant.
     *
     * @param id identifiant de l'enseignant
     * @return EnseignantDto désactivé
     */
    @Override
    public EnseignantDto deleteEnseignant(final Long id) {
        Enseignant enseignant = enseignantRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun enseignant avec l'id " + id + " trouvé"
                ));
        enseignant.setStatut(TypeStatut.INACTIF);
        enseignant = enseignantRepository.save(enseignant);

        return mapper.map(enseignant, EnseignantDto.class);
    }


    /**
     * Récupération de la liste des matières.
     *
     * @return MatiereDtoList contenant toutes les matières actives
     */
    @Override
    public MatiereDtoList fetchMatiere() {
        List<MatiereDto> matiereDtos = matiereRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(m -> mapper.map(m, MatiereDto.class))
                .collect(Collectors.toList());

        return MatiereDtoList.of(matiereDtos);
    }

    /**
     * Création d'une matière.
     *
     * @param dto données de la matière à créer
     * @return MatiereDto créé
     */
    @Override
    public MatiereDto createMatiere(final MatiereDto dto) {
        Matiere matiere = mapper.map(dto, Matiere.class);
        matiere = matiereRepository.save(matiere);
        return mapper.map(matiere, MatiereDto.class);
    }

    /**
     * Mise à jour d'une matière.
     *
     * @param dto données de la matière à mettre à jour
     * @return MatiereDto mis à jour
     */
    @Override
    public MatiereDto updateMatiere(final MatiereDto dto) {
        Matiere matiere = mapper.map(dto, Matiere.class);
        matiere = matiereRepository.save(matiere);
        return mapper.map(matiere, MatiereDto.class);
    }

    /**
     * Suppression (désactivation) d'une matière.
     *
     * @param id identifiant de la matière
     * @return MatiereDto désactivé
     */
    @Override
    public MatiereDto deleteMatiere(final Long id) {
        Matiere matiere = matiereRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucune matière avec l'id " + id + " trouvée"
                ));

        matiere.setStatut(TypeStatut.INACTIF);
        matiere = matiereRepository.save(matiere);

        return mapper.map(matiere, MatiereDto.class);
    }


    /**
     * Récupération de la liste des notes.
     *
     * @return NoteDtoList contenant toutes les notes actives
     */
    @Override
    public NoteDtoList fetchNote() {
        List<NoteDto> noteDtos = noteRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(n -> mapper.map(n, NoteDto.class))
                .collect(Collectors.toList());

        return NoteDtoList.of(noteDtos);
    }

    /**
     * Création d'une note.
     *
     * @param dto données de la note à créer
     * @return NoteDto créé
     */
    @Override
    public NoteDto createNote(final NoteDto dto) {
        Note note = mapper.map(dto, Note.class);
        note = noteRepository.save(note);
        return mapper.map(note, NoteDto.class);
    }

    /**
     * Mise à jour d'une note.
     *
     * @param dto données de la note à mettre à jour
     * @return NoteDto mis à jour
     */
    @Override
    public NoteDto updateNote(final NoteDto dto) {
        Note note = mapper.map(dto, Note.class);
        note = noteRepository.save(note);
        return mapper.map(note, NoteDto.class);
    }

    /**
     * Suppression (désactivation) d'une note.
     *
     * @param id identifiant de la note
     * @return NoteDto désactivé
     */
    @Override
    public NoteDto deleteNote(final Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucune note avec l'id " + id + " trouvée"
                ));

        note.setStatut(TypeStatut.INACTIF);
        note = noteRepository.save(note);

        return mapper.map(note, NoteDto.class);
    }


    /**
     * Récupération de la liste des cours.
     *
     * @return CoursDtoList
     */
    @Override
    public CoursDtoList fetchCours() {
        List<CoursDto> coursDtos = coursRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(c -> mapper.map(c, CoursDto.class))
                .collect(Collectors.toList());

        return CoursDtoList.of(coursDtos);
    }

    /**
     * Création d'un cours.
     *
     * @param dto données du cours
     * @return CoursDto créé
     */
    @Override
    public CoursDto createCours(final CoursDto dto) {
        Cours cours = mapper.map(dto, Cours.class);
        cours = coursRepository.save(cours);
        return mapper.map(cours, CoursDto.class);
    }

    /**
     * Mise à jour d'un cours.
     *
     * @param dto données du cours à mettre à jour
     * @return CoursDto mis à jour
     */
    @Override
    public CoursDto updateCours(final CoursDto dto) {
        Cours cours = mapper.map(dto, Cours.class);
        cours = coursRepository.save(cours);
        return mapper.map(cours, CoursDto.class);
    }

    /**
     * Suppression (désactivation) d'un cours.
     *
     * @param id identifiant du cours
     * @return CoursDto désactivé
     */
    @Override
    public CoursDto deleteCours(final Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun cours avec l'id " + id + " trouvé"
                ));

        cours.setStatut(TypeStatut.INACTIF);
        cours = coursRepository.save(cours);

        return mapper.map(cours, CoursDto.class);
    }



    /**
     * Récupération de la liste des bulletins.
     *
     * @return BulletinDtoList contenant tous les bulletins actifs
     */
    @Override
    public BulletinDtoList fetchBulletin() {
        List<BulletinDto> bulletinDtos = bulletinRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(b -> {
                    BulletinDto dto = mapper.map(b, BulletinDto.class);
                    dto.setEleveId(b.getEleve().getId()); // on ne renvoie que l'id de l'élève
                    return dto;
                })
                .collect(Collectors.toList());

        return BulletinDtoList.of(bulletinDtos);
    }

    /**
     * Création d'un bulletin.
     *
     * @param dto données du bulletin
     * @return BulletinDto créé
     */
    @Override
    public BulletinDto createBulletin(final BulletinDto dto) {
        Bulletin bulletin = new Bulletin();
        bulletin.setEleve(eleveRepository.findById(dto.getEleveId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun élève avec l'id " + dto.getEleveId() + " trouvé"
                )));
        bulletin.setPeriode(dto.getPeriode());
        bulletin.setMoyenneGenerale(dto.getMoyenneGenerale());
        bulletin.setRangClasse(dto.getRangClasse());
        bulletin.setAppreciationGenerale(dto.getAppreciationGenerale());
        bulletin = bulletinRepository.save(bulletin);
        return mapper.map(bulletin, BulletinDto.class);
    }

    /**
     * Mise à jour d'un bulletin.
     *
     * @param dto données du bulletin à mettre à jour
     * @return BulletinDto mis à jour
     */
    @Override
    public BulletinDto updateBulletin(final BulletinDto dto) {
        Bulletin bulletin = bulletinRepository.findById(dto.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun bulletin avec l'id " + dto.getId() + " trouvé"
                ));
        bulletin.setPeriode(dto.getPeriode());
        bulletin.setMoyenneGenerale(dto.getMoyenneGenerale());
        bulletin.setRangClasse(dto.getRangClasse());
        bulletin.setAppreciationGenerale(dto.getAppreciationGenerale());
        bulletin = bulletinRepository.save(bulletin);
        return mapper.map(bulletin, BulletinDto.class);
    }

    /**
     * Suppression (désactivation) d'un bulletin.
     *
     * @param id identifiant du bulletin
     * @return BulletinDto désactivé
     */
    @Override
    public BulletinDto deleteBulletin(final Long id) {
        Bulletin bulletin = bulletinRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucun bulletin avec l'id " + id + " trouvé"
                ));
        bulletin.setStatut(TypeStatut.INACTIF);
        bulletin = bulletinRepository.save(bulletin);
        return mapper.map(bulletin, BulletinDto.class);
    }

    /**
     * Récupération de la liste des évaluations.
     *
     * @return EvaluationDtoList contenant toutes les évaluations actives
     */
    @Override
    public EvaluationDtoList fetchEvaluation() {
        List<EvaluationDto> evaluationDtos = evaluationRepository.findAllByStatut(TypeStatut.ACTIF)
                .stream()
                .map(e -> mapper.map(e, EvaluationDto.class))
                .collect(Collectors.toList());

        return EvaluationDtoList.of(evaluationDtos);
    }

    /**
     * Création d'une évaluation.
     *
     * @param dto données de l'évaluation à créer
     * @return EvaluationDto créé
     */
    @Override
    public EvaluationDto createEvaluation(final EvaluationDto dto) {
        Evaluation evaluation = mapper.map(dto, Evaluation.class);
        evaluation = evaluationRepository.save(evaluation);
        return mapper.map(evaluation, EvaluationDto.class);
    }

    /**
     * Mise à jour d'une évaluation.
     *
     * @param dto données de l'évaluation à mettre à jour
     * @return EvaluationDto mis à jour
     */
    @Override
    public EvaluationDto updateEvaluation(final EvaluationDto dto) {
        Evaluation evaluation = mapper.map(dto, Evaluation.class);
        evaluation = evaluationRepository.save(evaluation);
        return mapper.map(evaluation, EvaluationDto.class);
    }


    /**
     * Suppression (désactivation) d'une évaluation.
     *
     * @param id identifiant de l'évaluation
     * @return EvaluationDto désactivé
     */
    @Override
    public EvaluationDto deleteEvaluation(final Long id) {
        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aucune évaluation avec l'id " + id + " trouvée"
                ));
        evaluation.setStatut(TypeStatut.INACTIF);
        evaluation = evaluationRepository.save(evaluation);

        return mapper.map(evaluation, EvaluationDto.class);
    }

    /**
     * Récupération de la liste des Statistique.
     *
     * @return DashboardDtoList
     */
    @Override
    public DashboardDtoList getDashboard() {
        // Récupérer tous les dashboards depuis la base
        List<Dashboard> dashboards = dashboardRepository.findAll();

        // Mapper chaque Dashboard en DashboardDto
        List<DashboardDto> dashboardDtos = dashboards.stream()
                .map(d -> mapper.map(d, DashboardDto.class))
                .collect(Collectors.toList());

        // Retourner dans un wrapper DashboardDtoList
        return DashboardDtoList.of(dashboardDtos); // utiliser la méthode of()
    }


}