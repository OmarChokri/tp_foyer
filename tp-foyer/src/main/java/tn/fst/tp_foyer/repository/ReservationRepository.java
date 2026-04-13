package tn.fst.tp_foyer.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp_foyer.entity.Reservation;
public interface ReservationRepository extends JpaRepository<Reservation, Long> {}