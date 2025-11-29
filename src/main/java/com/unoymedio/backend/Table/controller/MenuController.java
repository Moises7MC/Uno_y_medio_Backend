package com.unoymedio.backend.Table.controller;

import com.unoymedio.backend.Table.domain.Plato;
import com.unoymedio.backend.Table.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para el menú (platos).
 */
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final PlatoRepository platoRepository;

    @Autowired
    public MenuController(PlatoRepository platoRepository) {
        this.platoRepository = platoRepository;
    }

    /**
     * Endpoint para obtener la lista completa de platos.
     * URL: GET http://localhost:8080/api/menu
     * @return Lista de objetos Plato.
     */
    @GetMapping
    public List<Plato> getAllPlatos() {
        return platoRepository.findAll();
    }
}