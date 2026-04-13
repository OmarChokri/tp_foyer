package tn.fst.tp_foyer.service;
import tn.fst.tp_foyer.entity.Universite;
import java.util.List;
public interface IUniversiteService {
    Universite addUniversite(Universite u);
    Universite updateUniversite(Universite u);
    void removeUniversite(Long id);
    Universite retrieveUniversite(Long id);
    List<Universite> retrieveAllUniversites();
}