package com.ricardo.jacinto.bautista.proyecto_integrador.repository;

import com.ricardo.jacinto.bautista.proyecto_integrador.model.Saldo;
import com.ricardo.jacinto.bautista.proyecto_integrador.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SaldoRepository extends JpaRepository<Saldo, Long> {
    Optional<Saldo> findByUsuario(User usuario);
}
