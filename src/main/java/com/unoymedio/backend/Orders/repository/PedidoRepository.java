package com.unoymedio.backend.Orders.repository;

import com.unoymedio.backend.Orders.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de datos para la entidad Pedido.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}