package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entity.Foyer;
import java.util.List;

public interface FoyerRepository extends JpaRepository<Foyer, Long> {

    List<Foyer> findByNomFoyer(String nomFoyer);

    List<Foyer> findByCapaciteFoyerGreaterThan(Long capacite);
}
