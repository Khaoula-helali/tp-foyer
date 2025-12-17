package tn.esprit.tpfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.EtudiantDTO;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.service.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("/etudiant")
@AllArgsConstructor
public class EtudiantController {
    private final IEtudiantService etudiantService;

    @PostMapping("/add")
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping("/update")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantService.removeEtudiant(id);
    }

    @GetMapping("/all")
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return etudiantService.retrieveEtudiant(id);
    }

    // ========== DTO - MAPPING MANUEL ==========
    
    @GetMapping("/dto/all")
    public List<EtudiantDTO> getAllEtudiantsDTO() {
        return etudiantService.retrieveAllEtudiantsDTO();
    }

    @GetMapping("/dto/{id}")
    public EtudiantDTO getEtudiantDTOById(@PathVariable Long id) {
        return etudiantService.retrieveEtudiantDTO(id);
    }

    // ========== DTO - MAPSTRUCT (MAPPING AUTOMATIQUE) ==========

    @GetMapping("/dto/mapstruct/all")
    public List<EtudiantDTO> getAllEtudiantsDTOMapStruct() {
        return etudiantService.retrieveAllEtudiantsDTOMapStruct();
    }

    @GetMapping("/dto/mapstruct/{id}")
    public EtudiantDTO getEtudiantDTOByIdMapStruct(@PathVariable Long id) {
        return etudiantService.retrieveEtudiantDTOMapStruct(id);
    }

    // ========== CRUD AVEC DTO ==========

    @PostMapping("/dto/add")
    public EtudiantDTO addEtudiantDTO(@RequestBody EtudiantDTO etudiantDTO) {
        return etudiantService.addEtudiantDTO(etudiantDTO);
    }

    @PutMapping("/dto/update/{id}")
    public EtudiantDTO updateEtudiantDTO(@PathVariable Long id, @RequestBody EtudiantDTO etudiantDTO) {
        return etudiantService.updateEtudiantDTO(id, etudiantDTO);
    }
}
