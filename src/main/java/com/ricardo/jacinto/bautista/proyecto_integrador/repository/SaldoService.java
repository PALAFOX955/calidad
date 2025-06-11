package com.ricardo.jacinto.bautista.proyecto_integrador.repository;

import com.ricardo.jacinto.bautista.proyecto_integrador.model.Saldo;
import com.ricardo.jacinto.bautista.proyecto_integrador.model.User;
import com.ricardo.jacinto.bautista.proyecto_integrador.repository.SaldoRepository;
import com.ricardo.jacinto.bautista.proyecto_integrador.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SaldoService {

    private final SaldoRepository saldoRepository;
    private final UserRepository userRepository;

    public SaldoService(SaldoRepository saldoRepository, UserRepository userRepository) {
        this.saldoRepository = saldoRepository;
        this.userRepository = userRepository;
    }

    public Optional<Saldo> obtenerSaldoPorUsuario(Long usuarioId) {
        return userRepository.findById(usuarioId)
                .flatMap(saldoRepository::findByUsuario);
    }

    public Saldo recargarSaldo(Long usuarioId, double monto) {
        User usuario = userRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Saldo saldo = saldoRepository.findByUsuario(usuario)
                .orElse(new Saldo(usuario, 0.0));

        saldo.setCantidad(saldo.getCantidad() + monto);
        return saldoRepository.save(saldo);
    }

    public boolean descontarSaldo(Long usuarioId, double monto) {
        Optional<User> usuarioOpt = userRepository.findById(usuarioId);
        if (usuarioOpt.isEmpty()) return false;

        User usuario = usuarioOpt.get();
        Optional<Saldo> optSaldo = saldoRepository.findByUsuario(usuario);

        if (optSaldo.isPresent() && optSaldo.get().getCantidad() >= monto) {
            Saldo saldo = optSaldo.get();
            saldo.setCantidad(saldo.getCantidad() - monto);
            saldoRepository.save(saldo);
            return true;
        }

        return false;
    }
}
