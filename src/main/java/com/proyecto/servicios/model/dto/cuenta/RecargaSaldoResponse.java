package com.proyecto.servicios.model.dto.cuenta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecargaSaldoResponse {

    private String folioOperacion;
    private String numeroCuenta;
    private BigDecimal monto;
    private String metodo;
    private String referencia;
    private BigDecimal saldoAnterior;
    private BigDecimal saldoDisponibleActual;
    private LocalDateTime fechaOperacion;
    private String estatus;
    private String mensaje;
}
