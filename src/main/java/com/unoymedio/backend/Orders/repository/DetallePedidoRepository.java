package com.unoymedio.backend.Orders.repository;

import com.unoymedio.backend.Orders.domain.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de datos para la entidad DetallePedido.
 */
@Repository
public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Integer> {
}