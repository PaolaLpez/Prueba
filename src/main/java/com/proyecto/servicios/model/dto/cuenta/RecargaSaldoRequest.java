package com.proyecto.servicios.model.dto.cuenta;

import jakarta.validation.constraints.DecimalMax;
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
public class RecargaSaldoRequest {

    @NotBlank(message = "El número de cuenta es obligatorio")
    private String numeroCuenta;

    @NotNull(message = "El monto a recargar es obligatorio")
    @DecimalMin(value = "20.00", message = "El monto mínimo de recarga es de $20.00 MXN")
    @DecimalMax(value = "10000.00", message = "El monto máximo por operación es de $10,000.00 MXN")
    private BigDecimal monto;

    @NotBlank(message = "El método de recarga es obligatorio (TARJETA o SPEI)")
    private String metodo;

    private String referencia;
}
