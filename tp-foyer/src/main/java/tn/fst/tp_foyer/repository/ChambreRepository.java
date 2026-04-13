package tn.fst.tp_foyer.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import tn.fst.tp_foyer.entity.Chambre;
public interface ChambreRepository extends JpaRepository<Chambre, Long> {}