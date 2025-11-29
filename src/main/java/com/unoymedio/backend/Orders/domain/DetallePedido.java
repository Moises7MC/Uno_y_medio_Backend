package com.unoymedio.backend.Orders.domain;

import com.fasterxml.jackson.annotation.JsonIgnore; // <-- NUEVA IMPORTACIÓN
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "DetallePedido")
@Data
@NoArgsConstructor
@ToString(exclude = "pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relación Muchos a Uno
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedidoId", nullable = false)
    @JsonIgnore // <-- ¡CORRECCIÓN CLAVE! Ignora la referencia del padre al serializar JSON
    private Pedido pedido;

    // Mapeo de columnas con camelCase
    @Column(name = "platoId")
    private Integer platoId;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Column(name = "precioUnitario")
    private BigDecimal precioUnitario;
}