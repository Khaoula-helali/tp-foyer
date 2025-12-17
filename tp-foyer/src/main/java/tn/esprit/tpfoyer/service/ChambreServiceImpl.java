package tn.esprit.tpfoyer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.entity.TypeChambre;
import tn.esprit.tpfoyer.mapper.ChambreMapper;
import tn.esprit.tpfoyer.repository.ChambreRepository;
import tn.esprit.tpfoyer.repository.ReservationRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    private final ChambreRepository chambreRepository;
    private final ChambreMapper chambreMapper;
    private final ReservationRepository reservationRepository;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long idChambre) {
        return chambreRepository.findById(idChambre).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public Set<Reservation> getReservationsByChambre(Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        if (chambre != null) {
            return chambre.getReservations();
        }
        return new HashSet<>();
    }

    @Override
    public Bloc getBlocByChambreId(Long idChambre) {
        return chambreRepository.findBlocByChambreId(idChambre);
    }

    // ========== DTO ==========
    
    private ChambreDTO convertToDTO(Chambre chambre) {
        if (chambre == null) {
            return null;
        }
        
        String typeChambre = chambre.getTypeC() != null ? 
                            chambre.getTypeC().toString() : null;
        String nomBloc = chambre.getBloc() != null ? 
                        chambre.getBloc().getNomBloc() : null;
        
        return ChambreDTO.builder()
                .idChambre(chambre.getIdChambre())
                .numeroChambre(chambre.getNumeroChambre())
                .typeChambre(typeChambre)
                .nomBloc(nomBloc)
                .build();
    }

    @Override
    public List<ChambreDTO> retrieveAllChambresDTO() {
        return chambreRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ChambreDTO retrieveChambreDTO(Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        return convertToDTO(chambre);
    }

    // ========== MAPPING AUTOMATIQUE AVEC MAPSTRUCT ==========

    @Override
    public List<ChambreDTO> retrieveAllChambresDTOMapStruct() {
        List<Chambre> chambres = chambreRepository.findAll();
        return chambreMapper.toDTOList(chambres);
    }

    @Override
    public ChambreDTO retrieveChambreDTOMapStruct(Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        return chambreMapper.toDTO(chambre);
    }

    // ========== OPÉRATIONS CRUD AVEC DTO ==========

    @Override
    public ChambreDTO addChambreDTO(ChambreDTO chambreDTO) {
        // Conversion DTO -> Entité
        Chambre chambre = chambreMapper.toEntity(chambreDTO);
        // Sauvegarde
        Chambre saved = chambreRepository.save(chambre);
        // Conversion Entité -> DTO
        return chambreMapper.toDTO(saved);
    }

    @Override
    public ChambreDTO updateChambreDTO(Long id, ChambreDTO chambreDTO) {
        Chambre existing = chambreRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setNumeroChambre(chambreDTO.getNumeroChambre());
        Chambre updated = chambreRepository.save(existing);
        return chambreMapper.toDTO(updated);
    }

    // ========== AFFECTATIONS CHAMBRE ↔ RESERVATION ==========

    @Override
    public Chambre ajouterChambreEtReservationAssociee(Chambre chambre, Reservation reservation) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre reserverChambre(Long idChambre, String idReservation) {
        Chambre chambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable avec ID: " + idChambre));
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec ID: " + idReservation));
        chambre.getReservations().add(reservation);
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre annulerReservation(Long idChambre, String idReservation) {
        Chambre chambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable avec ID: " + idChambre));
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable avec ID: " + idReservation));
        chambre.getReservations().remove(reservation);
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> getChambresByType(TypeChambre typeChambre) {
        return chambreRepository.findByTypeC(typeChambre);
    }

    @Override
    public Chambre getChambreByNumero(Long numeroChambre) {
        return chambreRepository.findByNumeroChambre(numeroChambre);
    }
}
