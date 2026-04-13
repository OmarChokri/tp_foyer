package tn.fst.tp_foyer.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.fst.tp_foyer.entity.Bloc;
import tn.fst.tp_foyer.repository.BlocRepository;
import tn.fst.tp_foyer.service.IBlocService;
import java.util.List;

@Service
public class BlocServiceImpl implements IBlocService {

    @Autowired
    BlocRepository blocRepository;

    @Override
    public Bloc addBloc(Bloc b) {
        return blocRepository.save(b);
    }

    @Override
    public Bloc updateBloc(Bloc b) {
        return blocRepository.save(b);
    }

    @Override
    public void removeBloc(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public Bloc retrieveBloc(Long id) {
        return blocRepository.findById(id).orElse(null);
    }

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepository.findAll();
    }
}