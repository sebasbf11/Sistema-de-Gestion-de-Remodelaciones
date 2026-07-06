/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
/**
 *
 * @author Monica Aleman
 */

@Entity
@Table(name = "tareas_proyecto")
public class TareaProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoCliente proyecto;

    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoTarea estado;

    private int orden;

    protected TareaProyecto() {
    }

    public TareaProyecto(ProyectoCliente proyecto, String nombre, EstadoTarea estado, int orden) {
        this.proyecto = proyecto;
        this.nombre = nombre;
        this.estado = estado;
        this.orden = orden;
    }

    public String getNombre() {
        return nombre;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public int getOrden() {
        return orden;
    }
}



