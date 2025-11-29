package com.unoymedio.backend.Table.repository;

import com.unoymedio.backend.Table.domain.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de datos para la entidad Mesa.
 * Proporciona métodos para interactuar con la tabla Mesas en la DB.
 * JpaRepository ya incluye el método findAll() que necesitamos.
 */
@Repository
public interface MesaRepository extends JpaRepository<Mesa, Integer> {

    // JpaRepository ya ofrece:
    // List<Mesa> findAll(); // Para obtener todas las mesas
    // Optional<Mesa> findById(Integer id); // Para buscar por ID
    // ... y muchos más
}