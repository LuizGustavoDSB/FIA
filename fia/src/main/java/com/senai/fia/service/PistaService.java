package com.senai.fia.service;

import com.senai.fia.model.Pista;
import com.senai.fia.repository.PistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PistaService {
    private final PistaRepository pistaRepository;

    public PistaService(PistaRepository pistaRepository) {
        this.pistaRepository = pistaRepository;
    }

    public List getAll(){return pistaRepository.findAll();}

    public Pista getId(Integer id){return pistaRepository.findById(id).orElseThrow(() -> new RuntimeException("Pista não encontrada."));}

    public Pista save(Pista pista){return pistaRepository.save(pista);}

    public void delete(Integer id){pistaRepository.deleteById(id);}

}
