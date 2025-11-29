package com.unoymedio.backend.Caja.repository;

import com.unoymedio.backend.Caja.domain.Caja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CajaRepository extends JpaRepository<Caja, Integer> {

    /**
     * Busca la sesión de caja actual, que es aquella que no tiene hora de cierre.
     * Asumimos que solo hay una sesión abierta a la vez (ClosingTime es NULL).
     */
    Optional<Caja> findByClosingTimeIsNull();
}