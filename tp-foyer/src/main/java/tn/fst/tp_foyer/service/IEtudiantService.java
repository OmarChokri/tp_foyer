package tn.fst.tp_foyer.service;
import tn.fst.tp_foyer.entity.Etudiant;
import java.util.List;
public interface IEtudiantService {
    Etudiant addEtudiant(Etudiant e);
    Etudiant updateEtudiant(Etudiant e);
    void removeEtudiant(Long id);
    Etudiant retrieveEtudiant(Long id);
    List<Etudiant> retrieveAllEtudiants();
}