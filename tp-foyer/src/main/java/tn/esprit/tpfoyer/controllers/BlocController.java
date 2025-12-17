package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.service.IBlocService;

import java.util.List;

@RestController
@RequestMapping("/bloc")
@AllArgsConstructor
@Tag(name="Gestion des blocs")

public class BlocController {
    private final IBlocService blocService;

    @PostMapping("/add")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @PutMapping("/update")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteBloc(@PathVariable Long id) {
        blocService.removeBloc(id);
    }

    @Operation(description ="You can test")
    @GetMapping("/all")
    public List<Bloc> getAllBlocs() {
        return blocService.retrieveAllBlocs();
    }

    @GetMapping("/{id}")
    public Bloc getBlocById(@PathVariable Long id) {
        return blocService.retrieveBloc(id);
    }

    // Afficher la liste des blocs non affectés à aucun foyer
    @GetMapping("/non-affectes")
    public List<Bloc> getBlocsNonAffectes() {
        return blocService.getBlocsNonAffectes();
    }

    // Récupérer les blocs qui ont une capacité supérieure à 30
    @GetMapping("/capacite-superieure/{capacite}")
    public List<Bloc> getBlocsByCapaciteSuperieure(@PathVariable Long capacite) {
        return blocService.getBlocsByCapaciteSuperieure(capacite);
    }

    // Récupérer les blocs qui ont un nom qui commence par A
    @GetMapping("/nom-commence-par/{prefix}")
    public List<Bloc> getBlocsByNomStartingWith(@PathVariable String prefix) {
        return blocService.getBlocsByNomStartingWith(prefix);
    }

    // Récupérer les blocs qui ont un nom qui commence par A et une capacité supérieure à 30
    @GetMapping("/nom-capacite/{prefix}/{capacite}")
    public List<Bloc> getBlocsByNomStartingWithAndCapaciteSuperieure(
            @PathVariable String prefix,
            @PathVariable Long capacite) {
        return blocService.getBlocsByNomStartingWithAndCapaciteSuperieure(prefix, capacite);
    }
}
