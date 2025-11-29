package com.unoymedio.backend.Caja.controller;

import com.unoymedio.backend.Caja.domain.Caja;
import com.unoymedio.backend.Caja.repository.CajaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Controlador REST para la gestión del flujo de caja (Caja Flow).
 */
@RestController
@RequestMapping("/api/caja")
public class CajaController {

    private final CajaRepository repository;

    @Autowired
    public CajaController(CajaRepository repository) {
        this.repository = repository;
    }

    /**
     * Endpoint para obtener el estado actual de la caja.
     * URL: GET http://localhost:8080/api/Caja
     */
    @GetMapping
    public ResponseEntity<Caja> getCurrentCaja() {
        return repository.findByClosingTimeIsNull()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para abrir una nueva sesión de caja.
     * URL: POST http://localhost:8080/api/Caja/open
     * Body: { "initialBalance": 100.00 }
     */
    @PostMapping("/open")
    @Transactional
    public ResponseEntity<Caja> openCaja(@RequestBody Map<String, BigDecimal> request) {
        if (repository.findByClosingTimeIsNull().isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // Ya hay una abierta
        }

        BigDecimal initialBalance = request.getOrDefault("initialBalance", BigDecimal.ZERO);

        Caja newFlow = new Caja();
        newFlow.setInitialBalance(initialBalance);
        newFlow.setTotalSales(BigDecimal.ZERO);
        newFlow.setOpeningTime(LocalDateTime.now());
        newFlow.setFinalBalance(BigDecimal.ZERO);

        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(newFlow));
    }

    /**
     * Endpoint para registrar una venta y sumar al total de ventas.
     * ESTE ES EL CRÍTICO para "Cerrar Cuenta y Liberar"
     * URL: PUT http://localhost:8080/api/Caja/sale
     * Body: { "amount": 534.00 }
     */
    @PutMapping("/sale")
    @Transactional
    public ResponseEntity<Caja> registerSale(@RequestBody Map<String, BigDecimal> request) {
        return repository.findByClosingTimeIsNull()
                .map(currentFlow -> {
                    BigDecimal amount = request.getOrDefault("amount", BigDecimal.ZERO);

                    // Sumar la venta al total acumulado
                    currentFlow.setTotalSales(currentFlow.getTotalSales().add(amount));

                    return ResponseEntity.ok(repository.save(currentFlow));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build()); // Caja no encontrada
    }

    /**
     * Endpoint para cerrar la sesión de caja actual.
     * URL: POST http://localhost:8080/api/Caja/close
     */
    @PostMapping("/close")
    @Transactional
    public ResponseEntity<Caja> closeCaja() {
        return repository.findByClosingTimeIsNull()
                .map(currentFlow -> {
                    // Calcular el saldo final
                    BigDecimal finalBalance = currentFlow.getInitialBalance().add(currentFlow.getTotalSales());

                    currentFlow.setClosingTime(LocalDateTime.now());
                    currentFlow.setFinalBalance(finalBalance);

                    return ResponseEntity.ok(repository.save(currentFlow));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build()); // No hay caja abierta
    }
}