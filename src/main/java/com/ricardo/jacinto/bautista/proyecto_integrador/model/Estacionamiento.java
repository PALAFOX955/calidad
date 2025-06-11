package com.ricardo.jacinto.bautista.proyecto_integrador.model;

import jakarta.persistence.*;

@Entity
public class Estacionamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String horario;
    private double costo;

    private String direccion;
    private int disponibles;        //

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    public String getDireccion() { return direccion; }   // NUEVO
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public int getDisponibles() { return disponibles; }  // NUEVO
    public void setDisponibles(int disponibles) { this.disponibles = disponibles; }
}
