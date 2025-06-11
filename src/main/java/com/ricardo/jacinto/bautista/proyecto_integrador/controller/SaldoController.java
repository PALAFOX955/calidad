// SaldoController.java
package com.ricardo.jacinto.bautista.proyecto_integrador.controller;

import com.ricardo.jacinto.bautista.proyecto_integrador.model.Saldo;
import com.ricardo.jacinto.bautista.proyecto_integrador.repository.SaldoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/saldo")
public class SaldoController {

    private final SaldoService saldoService;

    public SaldoController(SaldoService saldoService) {
        this.saldoService = saldoService;
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<Saldo> obtenerSaldo(@PathVariable Long usuarioId) {
        return saldoService.obtenerSaldoPorUsuario(usuarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/recargar")
    public ResponseEntity<Saldo> recargar(@RequestParam Long usuarioId, @RequestParam Double monto) {
        Saldo saldo = saldoService.recargarSaldo(usuarioId, monto);
        return ResponseEntity.ok(saldo);
    }

    @PostMapping("/descontar")
    public ResponseEntity<String> descontar(@RequestParam Long usuarioId, @RequestParam Double monto) {
        boolean exito = saldoService.descontarSaldo(usuarioId, monto);
        if (exito) {
            return ResponseEntity.ok("Descuento realizado");
        } else {
            return ResponseEntity.badRequest().body("Saldo insuficiente");
        }
    }
}
