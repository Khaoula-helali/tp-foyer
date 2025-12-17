package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import java.util.List;

public interface IEtudiantService {

    List<Etudiant> retrieveAllEtudiants();

    Etudiant retrieveEtudiant(Long idEtudiant);

    Etudiant addEtudiant(Etudiant etudiant);

    void removeEtudiant(Long idEtudiant);

    Etudiant updateEtudiant(Etudiant etudiant);

    // Méthodes DTO - Mapping Manuel
    List<EtudiantDTO> retrieveAllEtudiantsDTO();
    EtudiantDTO retrieveEtudiantDTO(Long idEtudiant);
    
    // Méthodes DTO - MapStruct (Mapping Automatique)
    List<EtudiantDTO> retrieveAllEtudiantsDTOMapStruct();
    EtudiantDTO retrieveEtudiantDTOMapStruct(Long idEtudiant);
    
    // Opérations CRUD avec DTO
    EtudiantDTO addEtudiantDTO(EtudiantDTO etudiantDTO);
    EtudiantDTO updateEtudiantDTO(Long id, EtudiantDTO etudiantDTO);
}
