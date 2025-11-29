package com.unoymedio.backend.Table.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que mapea la tabla 'Mesas' en la base de datos SQL Server.
 */
@Entity
@Table(name = "Mesas") // Nombre de la tabla en la base de datos
@Data // Genera automáticamente getters, setters, toString, equals y hashCode (Lombok)
@NoArgsConstructor // Genera un constructor sin argumentos (Lombok)
public class Mesa {

    @Id
    // El ID de la tabla Mesas debe ser un entero
    // Asumimos que es auto-generado por la DB (Identity)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Columna para el nombre de la mesa (e.g., "Mesa 1", "Barra")
    @Column(name = "NombreMesa")
    private String nombreMesa;

    // En el futuro, podrías añadir más campos como 'estado' (libre/ocupada) o 'capacidad'

    // NOTA: Los nombres de las variables (id, nombreMesa) deben coincidir con
    // las columnas de tu tabla Mesas (id, NombreMesa), aunque JPA puede ser flexible.
    // Usamos 'nombreMesa' siguiendo la convención de Java (camelCase) para
    // que funcione mejor con Lombok y la deserialización JSON.
}