package com.ricardo.jacinto.bautista.proyecto_integrador.controller;

import com.ricardo.jacinto.bautista.proyecto_integrador.model.Estacionamiento;
import com.ricardo.jacinto.bautista.proyecto_integrador.service.EstacionamientoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estacionamientos")
@CrossOrigin(origins = "*") // Permite acceso desde Android
public class EstacionamientoController {

    private final EstacionamientoService service;

    public EstacionamientoController(EstacionamientoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Estacionamiento> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Estacionamiento create(@RequestBody Estacionamiento estacionamiento) {
        return service.save(estacionamiento);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
