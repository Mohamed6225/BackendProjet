package ProjetEcole.BackendProjet.config;

import ProjetEcole.BackendProjet.domain.*;
import ProjetEcole.BackendProjet.dto.*;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration de ModelMapper pour le mapping entre DTOs et Entities
 *
 * @author : MOHAMED
 * @version : 1.0
 * @since : 10/12/2025
 */
@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Configuration générale
        modelMapper.getConfiguration()
                .setSkipNullEnabled(true)
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setAmbiguityIgnored(true);

        // ===========================
        // ABSENCE
        // ===========================
        modelMapper.createTypeMap(AbsenceDto.class, Absence.class)
                .addMappings(mapper -> {
                    mapper.skip(Absence::setUtilisateur);
                });

        // ===========================
        // ELEVE
        // ===========================
        modelMapper.createTypeMap(EleveDto.class, Eleve.class)
                .addMappings(mapper -> {

                    mapper.skip(Eleve::setClasse);

                });

        // ===========================
        // PARENT
        // ===========================


        // ===========================
        // NOTE
        // ===========================
        modelMapper.createTypeMap(NoteDto.class, Note.class)
                .addMappings(mapper -> {
                    mapper.skip(Note::setEleve);
                    mapper.skip(Note::setEvaluation);
                });

        // ===========================
        // COURS
        // ===========================
        modelMapper.createTypeMap(CoursDto.class, Cours.class)
                .addMappings(mapper -> {
                    mapper.skip(Cours::setMatiere);
                    mapper.skip(Cours::setEnseignant);
                    mapper.skip(Cours::setClasse);
                });

        // ===========================
        // BULLETIN
        // ===========================
        modelMapper.createTypeMap(BulletinDto.class, Bulletin.class)
                .addMappings(mapper -> {
                    mapper.skip(Bulletin::setEleve);
                });

        // ===========================
        // EVALUATION
        // ===========================
        modelMapper.createTypeMap(EvaluationDto.class, Evaluation.class)
                .addMappings(mapper -> {
                    mapper.skip(Evaluation::setMatiere);
                    mapper.skip(Evaluation::setEnseignant);
                });

        return modelMapper;
    }
}