package tn.esprit.tpfoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Mapper MapStruct pour la conversion automatique Etudiant <-> EtudiantDTO
 * MapStruct génère automatiquement l'implémentation à la compilation
 */
@Mapper(componentModel = "spring")
public interface EtudiantMapper {

    /**
     * Convertit Etudiant (entité) vers EtudiantDTO
     * - Ignore le champ CIN (sécurité)
     * - Formate la date avec la méthode personnalisée formatDate
     */
    @Mapping(target = "dateNaissance", source = "dateNaissance", qualifiedByName = "formatDate")
    EtudiantDTO toDTO(Etudiant etudiant);

    /**
     * Convertit une liste d'Etudiant vers une liste d'EtudiantDTO
     */
    List<EtudiantDTO> toDTOList(List<Etudiant> etudiants);

    /**
     * Convertit EtudiantDTO vers Etudiant (entité)
     * Utilisé lors de la création/modification d'un étudiant
     */
    @Mapping(target = "dateNaissance", source = "dateNaissance", qualifiedByName = "parseDate")
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "cin", ignore = true)  // Le CIN devra être défini manuellement
    Etudiant toEntity(EtudiantDTO dto);

    /**
     * Méthode personnalisée pour formater Date -> String (dd/MM/yyyy)
     */
    @Named("formatDate")
    default String formatDate(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        return dateFormat.format(date);
    }

    /**
     * Méthode personnalisée pour parser String -> Date (dd/MM/yyyy)
     */
    @Named("parseDate")
    default Date parseDate(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            return dateFormat.parse(dateString);
        } catch (Exception e) {
            return null;
        }
    }
}
