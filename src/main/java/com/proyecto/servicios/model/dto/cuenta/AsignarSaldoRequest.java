package com.proyecto.servicios.model.dto.cuenta;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AsignarSaldoRequest {

    @NotBlank(message = "El número de cuenta es obligatorio")
    private String numeroCuenta;

    @NotNull(message = "El monto a asignar es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto mínimo a asignar debe ser mayor a 0")
    private BigDecimal monto;

    private String concepto;
}
