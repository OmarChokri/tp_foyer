package tn.fst.tp_foyer.service;

import tn.fst.tp_foyer.entity.Bloc;
import java.util.List;

public interface IBlocService {
    Bloc addBloc(Bloc b);
    Bloc updateBloc(Bloc b);
    void removeBloc(Long id);
    Bloc retrieveBloc(Long id);
    List<Bloc> retrieveAllBlocs();
}