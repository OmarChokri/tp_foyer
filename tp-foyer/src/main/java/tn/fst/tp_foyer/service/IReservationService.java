package tn.fst.tp_foyer.service;
import tn.fst.tp_foyer.entity.Reservation;
import java.util.List;
public interface IReservationService {
    Reservation addReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    void removeReservation(Long id);
    Reservation retrieveReservation(Long id);
    List<Reservation> retrieveAllReservations();
}