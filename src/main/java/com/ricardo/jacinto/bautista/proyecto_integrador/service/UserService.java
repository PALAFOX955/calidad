package com.ricardo.jacinto.bautista.proyecto_integrador.service;

import com.ricardo.jacinto.bautista.proyecto_integrador.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public boolean login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password).isPresent();
    }
}

