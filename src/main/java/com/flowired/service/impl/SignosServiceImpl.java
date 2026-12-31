package com.flowired.service.impl;

import com.flowired.model.Signos;
import com.flowired.repo.IGenericRepo;
import com.flowired.repo.ISignosRepo;
import com.flowired.service.ISignosService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignosServiceImpl extends CRUDImpl<Signos, Integer> implements ISignosService {

    private final ISignosRepo repo;

    @Override
    protected IGenericRepo<Signos, Integer> getRepo() {
        return repo;
    }
}
