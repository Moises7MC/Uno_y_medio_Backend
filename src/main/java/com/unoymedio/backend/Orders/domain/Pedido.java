package com.unoymedio.backend.Orders.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Pedidos")
@Data
@NoArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // CORRECCIÓN: Mapeo explícito a la columna mesaId
    @Column(name = "mesaId")
    private Integer mesaId;

    @Column(name = "estado")
    private String estado;

    // CORRECCIÓN: Mapeo explícito a la columna total
    @Column(name = "total")
    private BigDecimal total;

    // CORRECCIÓN: Mapeo explícito a la columna fechaCreacion
    @Column(name = "fechaCreacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    // Relación de uno a muchos: 'mappedBy' apunta a la variable 'pedido' en DetallePedido
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePedido> detalles;
}