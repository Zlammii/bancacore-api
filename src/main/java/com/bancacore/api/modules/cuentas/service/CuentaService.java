package com.bancacore.api.modules.cuentas.service;

import com.bancacore.api.modules.cuentas.domain.Cuenta;
import com.bancacore.api.modules.cuentas.repository.CuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    @Transactional
    public Cuenta crearCuenta(String numeroCuenta, String titular, BigDecimal saldoInicial) {

        if (saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }

        if (cuentaRepository.findByNumeroCuenta(numeroCuenta).isPresent()) {
            throw new IllegalArgumentException("Ya existe una cuenta con ese número");
        }

        Cuenta nuevaCuenta = new Cuenta(numeroCuenta, titular, saldoInicial);

        return cuentaRepository.save(nuevaCuenta);

    }

    @Transactional(readOnly = true)
    public Cuenta obtenerPorNumeroCuenta(String numeroCuenta) {

        return cuentaRepository.findByNumeroCuenta(numeroCuenta).orElseThrow(() -> new IllegalArgumentException("No existe una cuenta con ese número"));

    }

}
