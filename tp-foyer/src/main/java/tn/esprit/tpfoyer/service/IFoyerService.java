package tn.esprit.tpfoyer.service;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.entity.Foyer;
import java.util.List;

public interface IFoyerService {

    List<Foyer> retrieveAllFoyers();

    Foyer retrieveFoyer(Long idFoyer);

    Foyer addFoyer(Foyer foyer);

    void removeFoyer(Long idFoyer);

    Foyer updateFoyer(Foyer foyer);

    // ========== Affectation ==========
    Foyer ajouterFoyerEtBlocAssocie(Foyer foyer, Bloc bloc);
    Foyer affecterBlocAFoyer(Long idBloc, Long idFoyer);
    Foyer desaffecterBlocDeFoyer(Long idBloc, Long idFoyer);
}
