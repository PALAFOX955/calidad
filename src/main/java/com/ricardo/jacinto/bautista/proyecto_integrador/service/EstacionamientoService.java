package com.ricardo.jacinto.bautista.proyecto_integrador.service;

import com.ricardo.jacinto.bautista.proyecto_integrador.model.Estacionamiento;
import com.ricardo.jacinto.bautista.proyecto_integrador.repository.EstacionamientoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstacionamientoService {

    private final EstacionamientoRepository repository;

    public EstacionamientoService(EstacionamientoRepository repository) {
        this.repository = repository;
    }

    public List<Estacionamiento> getAll() {
        return repository.findAll();
    }

    public Estacionamiento save(Estacionamiento estacionamiento) {
        return repository.save(estacionamiento);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
