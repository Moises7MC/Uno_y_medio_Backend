package com.unoymedio.backend.Table.controller;

import com.unoymedio.backend.Table.domain.Mesa;
import com.unoymedio.backend.Table.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para manejar las peticiones relacionadas con las mesas.
 */
@RestController
@RequestMapping("/api/mesas")
// @CrossOrigin(origins = "*") // Ya configurado globalmente en application.properties
public class MesaController {

    private final MesaRepository mesaRepository;

    @Autowired
    public MesaController(MesaRepository mesaRepository) {
        this.mesaRepository = mesaRepository;
    }

    /**
     * Endpoint para obtener la lista de todas las mesas.
     * URL: GET http://localhost:8080/api/mesas
     * @return Lista de objetos Mesa.
     */
    @GetMapping
    public List<Mesa> getAllMesas() {
        // Usamos el método findAll() que nos proporciona JpaRepository
        return mesaRepository.findAll();
    }
}