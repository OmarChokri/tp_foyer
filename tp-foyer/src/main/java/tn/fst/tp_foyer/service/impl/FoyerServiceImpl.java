package tn.fst.tp_foyer.service.impl;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.fst.tp_foyer.entity.Foyer;
import tn.fst.tp_foyer.repository.FoyerRepository;
import tn.fst.tp_foyer.service.IFoyerService;
import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServiceImpl implements IFoyerService {
    FoyerRepository foyerRepository;

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public void removeFoyer(Long id) {
        foyerRepository.deleteById(id);
    }

    @Override
    public Foyer retrieveFoyer(Long id) {
        return foyerRepository.findById(id).orElse(null);
    }

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }
}