package com.unoymedio.backend.Caja.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que mapea el flujo de caja (apertura y cierre).
 */
@Entity
@Table(name = "Caja") // Asumimos que la tabla se llama CashFlow o Caja
@Data
@NoArgsConstructor
public class Caja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "InitialBalance")
    private BigDecimal initialBalance;

    @Column(name = "TotalSales")
    private BigDecimal totalSales; // Acumulado de ventas

    @Column(name = "OpeningTime")
    private LocalDateTime openingTime;

    @Column(name = "ClosingTime")
    private LocalDateTime closingTime;

    // Campo calculado para la DB (FinalBalance) o usado en el cierre
    @Column(name = "FinalBalance")
    private BigDecimal finalBalance;
}