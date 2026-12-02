package com.proyecto.servicios.service;

import com.proyecto.servicios.model.dto.cuenta.AsignarSaldoRequest;
import com.proyecto.servicios.model.dto.cuenta.CuentaResponse;
import com.proyecto.servicios.model.dto.cuenta.RecargaSaldoRequest;
import com.proyecto.servicios.model.dto.cuenta.RecargaSaldoResponse;
import com.proyecto.servicios.model.dto.cuenta.TransferenciaRequest;
import com.proyecto.servicios.model.dto.cuenta.TransferenciaResponse;

import java.math.BigDecimal;
import java.util.List;

public interface CuentaService {

    CuentaResponse consultarPorNumeroCuenta(String numeroCuenta);
    List<CuentaResponse> consultarCuentasActivas();
    BigDecimal consultarSaldo(String numeroCuenta);
    TransferenciaResponse realizarTransferencia(TransferenciaRequest request);
    CuentaResponse asignarSaldo(AsignarSaldoRequest request);
    RecargaSaldoResponse recargarSaldo(RecargaSaldoRequest request);
}
