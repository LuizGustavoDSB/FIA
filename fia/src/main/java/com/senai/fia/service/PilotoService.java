package com.senai.fia.service;

import com.senai.fia.model.Piloto;
import com.senai.fia.repository.PilotoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilotoService {
    private final PilotoRepository pilotoRepository;

    public PilotoService(PilotoRepository pilotoRepository) {
        this.pilotoRepository = pilotoRepository;
    }

    public List getAll(){return pilotoRepository.findAll();}

    public Piloto getId(Integer id){return pilotoRepository.findById(id).orElseThrow(() -> new RuntimeException("Piloto não encontrado."));}

    public Piloto save(Piloto piloto){return pilotoRepository.save(piloto);}

    public void delete(Integer id){pilotoRepository.deleteById(id);}

}
