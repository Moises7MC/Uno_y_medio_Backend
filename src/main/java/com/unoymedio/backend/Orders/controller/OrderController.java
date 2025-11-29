package com.unoymedio.backend.Orders.controller;

import com.unoymedio.backend.Orders.domain.DetallePedido;
import com.unoymedio.backend.Orders.domain.Pedido;
import com.unoymedio.backend.Orders.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * Controlador REST para manejar la creación y actualización de pedidos.
 */
@RestController
@RequestMapping("/api/pedidos")
public class OrderController {

    private final PedidoRepository pedidoRepository;

    @Autowired
    public OrderController(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    /**
     * Endpoint para recibir y guardar un nuevo pedido o actualizar uno existente.
     * En este caso, simplemente guardamos el pedido completo recibido.
     * URL: POST http://localhost:8080/api/pedidos
     *
     * @param pedido El objeto Pedido enviado por Flutter.
     * @return El Pedido guardado, con su ID asignado por la DB.
     */
    @PostMapping
    @Transactional
    public ResponseEntity<Pedido> saveNewOrder(@RequestBody Pedido pedido) {
        // Establecer la fecha de creación y asegurar la relación bidireccional
        pedido.setFechaCreacion(LocalDateTime.now());
        pedido.setEstado("ENVIADO"); // Estado inicial

        if (pedido.getDetalles() != null) {
            for (DetallePedido detalle : pedido.getDetalles()) {
                detalle.setPedido(pedido);
            }
        }

        Pedido savedPedido = pedidoRepository.save(pedido);
        return ResponseEntity.ok(savedPedido);
    }
}