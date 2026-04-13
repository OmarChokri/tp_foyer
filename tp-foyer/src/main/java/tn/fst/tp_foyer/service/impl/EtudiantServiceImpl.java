package tn.fst.tp_foyer.service.impl;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp_foyer.entity.Etudiant;
import tn.fst.tp_foyer.repository.EtudiantRepository;
import tn.fst.tp_foyer.service.IEtudiantService;
import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {
    EtudiantRepository etudiantRepository;

    @Override
    public Etudiant addEtudiant(Etudiant e) {
        return etudiantRepository.save(e);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e) {
        return etudiantRepository.save(e);
    }

    @Override
    public void removeEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }

    @Override
    public Etudiant retrieveEtudiant(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }
}