package com.bancacore.api.modules.cuentas.controller;

import com.bancacore.api.modules.cuentas.domain.Cuenta;
import com.bancacore.api.modules.cuentas.dto.CrearCuentaRequest;
import com.bancacore.api.modules.cuentas.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<Cuenta> obtenerPorNumeroCuenta(@PathVariable String numeroCuenta) {

        Cuenta cuenta = cuentaService.obtenerPorNumeroCuenta(numeroCuenta);
        return ResponseEntity.ok(cuenta);

    }

    @PostMapping
    public ResponseEntity<Cuenta> crearCuenta(@Valid @RequestBody CrearCuentaRequest request) {

        Cuenta cuentaCreada = cuentaService.crearCuenta(
                request.numeroCuenta(),
                request.titular(),
                request.saldoInicial()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(cuentaCreada);

    }

}
