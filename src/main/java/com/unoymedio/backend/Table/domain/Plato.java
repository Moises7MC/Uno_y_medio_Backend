package com.unoymedio.backend.Table.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Entidad que mapea la tabla 'Platos' en la base de datos.
 */
@Entity
@Table(name = "Platos")
@Data
@NoArgsConstructor
public class Plato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Asegúrate que el nombre de la columna coincida con tu DB (asumo Nombre)
    @Column(name = "Nombre")
    private String nombre;

    // Usamos BigDecimal para manejar dinero con precisión
    @Column(name = "Precio")
    private BigDecimal precio;

    // Mapeo simple: Solo necesitamos el ID de la categoría por ahora
    @Column(name = "CategoriaId")
    private Integer categoriaId;

    // NOTA: Para simplificar el JSON que va a Flutter,
    // usaremos el CategoriaId directamente, sin cargar toda la entidad Categoria.
}