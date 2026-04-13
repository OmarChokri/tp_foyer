package tn.fst.tp_foyer.service;
import tn.fst.tp_foyer.entity.Foyer;
import java.util.List;
public interface IFoyerService {
    Foyer addFoyer(Foyer f);
    Foyer updateFoyer(Foyer f);
    void removeFoyer(Long id);
    Foyer retrieveFoyer(Long id);
    List<Foyer> retrieveAllFoyers();
}