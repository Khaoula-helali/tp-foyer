
package tn.esprit.tpfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.service.IBlocService;

@RestController
@RequestMapping("/projetontroller")
@AllArgsConstructor

public class ProjectController {
 /*  private final IBlocService blocService;

    @PostMapping("/addProject")
    Projet addProjet(@RequestBody Projet projet) {
        return projetService.addOrUpdateProject(projet);
    }

    @PutMapping("/updateProject")
    Projet addProjet(@RequestBody Projet projet){
        return projetService.addOrUpdateProject(projet);
    }

    @DeleteMapping("/deleteProject/{idProjet}") //deuxieme methode @DeleteMapping("/deleteProject")
    void deleteProjet(@PathVariable long idProjet) {
        projetService.deleteProject(idProjet);
    }

    @GetMapping("/findAllProject")
    List<Projet> findAllProjects() {
        return projetService.findAllProjects();
    }

    @GetMapping("/findProject")
    Projet findProject(@RequestParam long idProjet){
        return projetService.findProject(idProjet);
    }


}*/
}