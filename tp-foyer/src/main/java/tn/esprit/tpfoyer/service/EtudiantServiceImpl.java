package tn.esprit.tpfoyer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.mapper.EtudiantMapper;
import tn.esprit.tpfoyer.repository.EtudiantRepository;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements IEtudiantService {

    EtudiantRepository etudiantRepository;
    EtudiantMapper etudiantMapper;

    @Autowired
    public void setEtudiantRepository(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @Autowired
    public void setEtudiantMapper(EtudiantMapper etudiantMapper) {
        this.etudiantMapper = etudiantMapper;
    }

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant retrieveEtudiant(Long idEtudiant) {
        return etudiantRepository.findById(idEtudiant).orElse(null);
    }

    @Override
    public Etudiant addEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void removeEtudiant(Long idEtudiant) {
        etudiantRepository.deleteById(idEtudiant);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    // ========== MAPPING MANUEL ==========
    
    private EtudiantDTO convertToDTO(Etudiant etudiant) {
        if (etudiant == null) {
            return null;
        }
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String dateFormatee = etudiant.getDateNaissance() != null ? 
                              dateFormat.format(etudiant.getDateNaissance()) : null;
        
        return EtudiantDTO.builder()
                .idEtudiant(etudiant.getIdEtudiant())
                .nomEt(etudiant.getNomEt())
                .prenomEt(etudiant.getPrenomEt())
                .ecole(etudiant.getEcole())
                .dateNaissance(dateFormatee)
                .build();
    }

    @Override
    public List<EtudiantDTO> retrieveAllEtudiantsDTO() {
        return etudiantRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EtudiantDTO retrieveEtudiantDTO(Long idEtudiant) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        return convertToDTO(etudiant);
    }

    // ========== MAPPING AUTOMATIQUE AVEC MAPSTRUCT ==========

    @Override
    public List<EtudiantDTO> retrieveAllEtudiantsDTOMapStruct() {
        List<Etudiant> etudiants = etudiantRepository.findAll();
        return etudiantMapper.toDTOList(etudiants);
    }

    @Override
    public EtudiantDTO retrieveEtudiantDTOMapStruct(Long idEtudiant) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        return etudiantMapper.toDTO(etudiant);
    }

    // ========== OPÉRATIONS CRUD AVEC DTO ==========

    @Override
    public EtudiantDTO addEtudiantDTO(EtudiantDTO etudiantDTO) {
        // Conversion DTO -> Entité
        Etudiant etudiant = etudiantMapper.toEntity(etudiantDTO);
        // Sauvegarde
        Etudiant saved = etudiantRepository.save(etudiant);
        // Conversion Entité -> DTO
        return etudiantMapper.toDTO(saved);
    }

    @Override
    public EtudiantDTO updateEtudiantDTO(Long id, EtudiantDTO etudiantDTO) {
        Etudiant existing = etudiantRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        // Mise à jour des champs
        existing.setNomEt(etudiantDTO.getNomEt());
        existing.setPrenomEt(etudiantDTO.getPrenomEt());
        existing.setEcole(etudiantDTO.getEcole());
        // Sauvegarde
        Etudiant updated = etudiantRepository.save(existing);
        // Conversion Entité -> DTO
        return etudiantMapper.toDTO(updated);
    }
}
