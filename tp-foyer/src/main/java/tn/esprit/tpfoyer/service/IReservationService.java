package tn.esprit.tpfoyer.service;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.entity.Reservation;
import java.util.List;
import java.util.Set;

public interface IReservationService {

    List<Reservation> retrieveAllReservations();

    Reservation retrieveReservation(String idReservation);

    Reservation addReservation(Reservation reservation);

    void removeReservation(String idReservation);

    Reservation updateReservation(Reservation reservation);

    Set<Etudiant> getEtudiantsByReservation(String idReservation);
}
