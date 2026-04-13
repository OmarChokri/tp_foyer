package tn.fst.tp_foyer.service;
import tn.fst.tp_foyer.entity.Chambre;
import java.util.List;
public interface IChambreService {
    Chambre addChambre(Chambre c);
    Chambre updateChambre(Chambre c);
    void removeChambre(Long id);
    Chambre retrieveChambre(Long id);
    List<Chambre> retrieveAllChambres();
}