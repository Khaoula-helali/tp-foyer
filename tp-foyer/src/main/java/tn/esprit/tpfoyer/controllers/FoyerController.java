package tn.esprit.tpfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Foyer;
import tn.esprit.tpfoyer.service.IFoyerService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/foyer")
@AllArgsConstructor
public class FoyerController {
    private final IFoyerService foyerService;

    @PostMapping("/add")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/update")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFoyer(@PathVariable Long id) {
        foyerService.removeFoyer(id);
    }

    @GetMapping("/all")
    public List<Foyer> getAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable Long id) {
        return foyerService.retrieveFoyer(id);
    }

    // ========== AFFECTATIONS BLOC ↔ FOYER ==========


    @PostMapping("/addWithBloc")
    public Foyer ajouterFoyerEtBloc(@RequestBody Map<String, Object> request) {
        Foyer foyer = new Foyer();
        foyer.setNomFoyer((String) ((Map<?, ?>) request.get("foyer")).get("nomFoyer"));
        foyer.setCapaciteFoyer(((Number) ((Map<?, ?>) request.get("foyer")).get("capaciteFoyer")).longValue());

        Bloc bloc = new Bloc();
        bloc.setNomBloc((String) ((Map<?, ?>) request.get("bloc")).get("nomBloc"));
        bloc.setCapaciteBloc(((Number) ((Map<?, ?>) request.get("bloc")).get("capaciteBloc")).longValue());

        return foyerService.ajouterFoyerEtBlocAssocie(foyer, bloc);
    }


    @PutMapping("/affecterBloc/{idBloc}/toFoyer/{idFoyer}")
    public Foyer affecterBlocAFoyer(@PathVariable Long idBloc, @PathVariable Long idFoyer) {
        return foyerService.affecterBlocAFoyer(idBloc, idFoyer);
    }


    @PutMapping("/desaffecterBloc/{idBloc}/fromFoyer/{idFoyer}")
    public Foyer desaffecterBlocDeFoyer(@PathVariable Long idBloc, @PathVariable Long idFoyer) {
        return foyerService.desaffecterBlocDeFoyer(idBloc, idFoyer);
    }
}
