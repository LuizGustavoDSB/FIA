package com.senai.fia.service;
import com.senai.fia.model.Carro;
import com.senai.fia.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    public List getAll() {return carroRepository.findAll();}

    public Carro getId(Integer id) {return carroRepository.findById(id).orElseThrow(() -> new RuntimeException("Carro não encontrado."));}

    public Carro save(Carro carro) {return carroRepository.save(carro);}

    public void delete(Integer id) {carroRepository.deleteById(id);}
}