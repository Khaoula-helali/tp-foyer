package tn.esprit.tpfoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.TypeChambre;

import java.util.List;

/**
 * Mapper MapStruct pour la conversion automatique Chambre <-> ChambreDTO
 * MapStruct génère automatiquement l'implémentation à la compilation
 */
@Mapper(componentModel = "spring")
public interface ChambreMapper {

    /**
     * Convertit Chambre (entité) vers ChambreDTO
     * - Transforme typeC (enum) en typeChambre (String)
     * - Extrait nomBloc du Bloc
     */
    @Mapping(target = "typeChambre", source = "typeC", qualifiedByName = "typeToString")
    @Mapping(target = "nomBloc", source = "bloc", qualifiedByName = "extractNomBloc")
    ChambreDTO toDTO(Chambre chambre);

    /**
     * Convertit une liste de Chambre vers une liste de ChambreDTO
     */
    List<ChambreDTO> toDTOList(List<Chambre> chambres);

    /**
     * Convertit ChambreDTO vers Chambre (entité)
     * Utilisé lors de la création/modification d'une chambre
     */
    @Mapping(target = "typeC", source = "typeChambre", qualifiedByName = "stringToType")
    @Mapping(target = "bloc", ignore = true)  // Le bloc devra être défini manuellement
    @Mapping(target = "reservations", ignore = true)
    Chambre toEntity(ChambreDTO dto);

    /**
     * Méthode personnalisée pour convertir TypeChambre (enum) -> String
     */
    @Named("typeToString")
    default String typeToString(TypeChambre type) {
        return type != null ? type.toString() : null;
    }

    /**
     * Méthode personnalisée pour extraire le nom du Bloc
     */
    @Named("extractNomBloc")
    default String extractNomBloc(Bloc bloc) {
        return bloc != null ? bloc.getNomBloc() : null;
    }

    /**
     * Méthode personnalisée pour convertir String -> TypeChambre (enum)
     */
    @Named("stringToType")
    default TypeChambre stringToType(String typeString) {
        if (typeString == null || typeString.isEmpty()) {
            return null;
        }
        try {
            return TypeChambre.valueOf(typeString);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
