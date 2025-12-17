package tn.esprit.tpfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.ChambreDTO;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Chambre;
import tn.esprit.tpfoyer.entity.Reservation;
import tn.esprit.tpfoyer.entity.TypeChambre;
import tn.esprit.tpfoyer.service.IChambreService;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/chambre")
@AllArgsConstructor
public class ChambreController {
    private final IChambreService chambreService;

    @PostMapping("/add")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping("/update")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteChambre(@PathVariable Long id) {
        chambreService.removeChambre(id);
    }

    @GetMapping("/all")
    public List<Chambre> getAllChambres() {
        return chambreService.retrieveAllChambres();
    }

    @GetMapping("/{id}")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreService.retrieveChambre(id);
    }

    @GetMapping("/{id}/bloc")
    public Bloc getBlocByChambreId(@PathVariable Long id) {
        return chambreService.getBlocByChambreId(id);
    }

    @GetMapping("/{id}/reservations")
    public Set<Reservation> getReservationsByChambre(@PathVariable Long id) {
        return chambreService.getReservationsByChambre(id);
    }

    // ========== DTO - MAPPING MANUEL ==========

    @GetMapping("/dto/all")
    public List<ChambreDTO> getAllChambresDTO() {
        return chambreService.retrieveAllChambresDTO();
    }

    @GetMapping("/dto/{id}")
    public ChambreDTO getChambreDTOById(@PathVariable Long id) {
        return chambreService.retrieveChambreDTO(id);
    }

    // ========== DTO - MAPSTRUCT (MAPPING AUTOMATIQUE) ==========

    @GetMapping("/dto/mapstruct/all")
    public List<ChambreDTO> getAllChambresDTOMapStruct() {
        return chambreService.retrieveAllChambresDTOMapStruct();
    }

    @GetMapping("/dto/mapstruct/{id}")
    public ChambreDTO getChambreDTOByIdMapStruct(@PathVariable Long id) {
        return chambreService.retrieveChambreDTOMapStruct(id);
    }

    // ========== CRUD AVEC DTO ==========

    @PostMapping("/dto/add")
    public ChambreDTO addChambreDTO(@RequestBody ChambreDTO chambreDTO) {
        return chambreService.addChambreDTO(chambreDTO);
    }

    @PutMapping("/dto/update/{id}")
    public ChambreDTO updateChambreDTO(@PathVariable Long id, @RequestBody ChambreDTO chambreDTO) {
        return chambreService.updateChambreDTO(id, chambreDTO);
    }

    // ========== AFFECTATIONS ==========


    @PostMapping("/addWithReservation")
    public Chambre ajouterChambreEtReservation(@RequestBody Map<String, Object> request) {
        // Créer la Chambre
        Chambre chambre = new Chambre();
        Map<?, ?> chambreData = (Map<?, ?>) request.get("chambre");
        chambre.setNumeroChambre(((Number) chambreData.get("numeroChambre")).longValue());
        chambre.setTypeC(tn.esprit.tpfoyer.entity.TypeChambre.valueOf((String) chambreData.get("typeC")));

        // Créer la Reservation
        Reservation reservation = new Reservation();
        Map<?, ?> reservationData = (Map<?, ?>) request.get("reservation");
        reservation.setAnneeUniversitaire(new Date());  // Simplification
        reservation.setEstValide((Boolean) reservationData.get("estValide"));

        return chambreService.ajouterChambreEtReservationAssociee(chambre, reservation);
    }


    @PutMapping("/reserver/{idChambre}/reservation/{idReservation}")
    public Chambre reserverChambre(@PathVariable Long idChambre, @PathVariable String idReservation) {
        return chambreService.reserverChambre(idChambre, idReservation);
    }

    @PutMapping("/annuler/{idChambre}/reservation/{idReservation}")
    public Chambre annulerReservation(@PathVariable Long idChambre, @PathVariable String idReservation) {
        return chambreService.annulerReservation(idChambre, idReservation);
    }

    //=============== KEYWORDS ================
    @GetMapping("/type/{typeChambre}")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre typeChambre) {
        return chambreService.getChambresByType(typeChambre);
    }

    // Afficher la chambre qui a un numéro donné
    @GetMapping("/numero/{numeroChambre}")
    public Chambre getChambreByNumero(@PathVariable Long numeroChambre) {
        return chambreService.getChambreByNumero(numeroChambre);
    }
}


