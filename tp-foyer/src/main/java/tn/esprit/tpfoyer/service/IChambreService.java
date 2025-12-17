package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.entity.TypeChambre;

import java.util.List;
import java.util.Set;

public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre retrieveChambre(Long idChambre);
    Chambre addChambre(Chambre c);
    void removeChambre(Long idChambre);
    Chambre updateChambre(Chambre c);
    Set<Reservation> getReservationsByChambre(Long idChambre);
    Bloc getBlocByChambreId(Long idChambre);
    
    // Méthodes DTO - Mapping Manuel
    List<ChambreDTO> retrieveAllChambresDTO();
    ChambreDTO retrieveChambreDTO(Long idChambre);
    
    // Méthodes DTO - MapStruct (Mapping Automatique)
    List<ChambreDTO> retrieveAllChambresDTOMapStruct();
    ChambreDTO retrieveChambreDTOMapStruct(Long idChambre);
    
    // Opérations CRUD avec DTO
    ChambreDTO addChambreDTO(ChambreDTO chambreDTO);
    ChambreDTO updateChambreDTO(Long id, ChambreDTO chambreDTO);

    // ========== Affectation ==========

    Chambre ajouterChambreEtReservationAssociee(Chambre chambre, Reservation reservation);
    Chambre reserverChambre(Long idChambre, String idReservation);
    Chambre annulerReservation(Long idChambre, String idReservation);

    //============ KEYWORDS ============

    List<Chambre> getChambresByType(TypeChambre typeChambre);
    Chambre getChambreByNumero(Long numeroChambre);
}

