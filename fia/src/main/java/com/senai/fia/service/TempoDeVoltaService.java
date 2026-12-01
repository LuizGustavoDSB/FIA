package com.senai.fia.service;

import com.senai.fia.model.Piloto;
import com.senai.fia.model.TempoDeVolta;
import com.senai.fia.repository.TempoDeVoltaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TempoDeVoltaService {
    private final TempoDeVoltaRepository tempoDeVoltaRepository;

    public TempoDeVoltaService(TempoDeVoltaRepository tempoDeVoltaRepository) {
        this.tempoDeVoltaRepository = tempoDeVoltaRepository;
    }

    public List getAll(){return tempoDeVoltaRepository.findAll();}

    public TempoDeVolta getId(Integer id){return tempoDeVoltaRepository.findById(id).orElseThrow(() -> new RuntimeException("Tempo de volta não encontrado."));}

    public TempoDeVolta save(TempoDeVolta tempoDeVolta){return tempoDeVoltaRepository.save(tempoDeVolta);}

    public void delete(Integer id){tempoDeVoltaRepository.deleteById(id);}
}
