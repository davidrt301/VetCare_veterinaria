package com.vdrt.vetcare.service.impl;

import com.vdrt.vetcare.model.Dueno;
import com.vdrt.vetcare.repository.DuenoRepository;
import com.vdrt.vetcare.service.DuenoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenoServiceImpl implements DuenoService {

    private final DuenoRepository duenoRepository;

    public DuenoServiceImpl(DuenoRepository duenoRepository) {
        this.duenoRepository = duenoRepository;
    }

    @Override
    public List<Dueno> listarTodos() {
        return duenoRepository.findAll();
    }
}
