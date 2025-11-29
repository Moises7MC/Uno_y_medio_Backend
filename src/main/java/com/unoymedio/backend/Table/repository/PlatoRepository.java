package com.unoymedio.backend.Table.repository;

import com.unoymedio.backend.Table.domain.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de datos para la entidad Plato.
 */
@Repository
public interface PlatoRepository extends JpaRepository<Plato, Integer> {

    // Podemos añadir consultas personalizadas aquí si es necesario
}