package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.entity.Bloc;
import java.util.List;

public interface IBlocService {

    List<Bloc> retrieveAllBlocs();

    Bloc retrieveBloc(Long idBloc);

    Bloc addBloc(Bloc bloc);

    void removeBloc(Long idBloc);

    Bloc updateBloc(Bloc bloc);

    List<Bloc> getBlocsNonAffectes();
    List<Bloc> getBlocsByCapaciteSuperieure(Long capacite);
    List<Bloc> getBlocsByNomStartingWith(String prefix);
    List<Bloc> getBlocsByNomStartingWithAndCapaciteSuperieure(String prefix, Long capacite);
}
