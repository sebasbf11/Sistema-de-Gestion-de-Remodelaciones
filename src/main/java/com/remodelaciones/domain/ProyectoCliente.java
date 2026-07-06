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

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "proyectos_cliente")
public class ProyectoCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Usuario cliente;

    @Column(nullable = false)
    private String nombre;

    private String categoria;

    private String responsable;

    private LocalDate fechaEntrega;

    private BigDecimal totalContrato;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoProyecto estado;

    protected ProyectoCliente() {
    }

    public ProyectoCliente(Usuario cliente, String nombre, String categoria, String responsable,
                           LocalDate fechaEntrega, BigDecimal totalContrato, EstadoProyecto estado) {
        this.cliente = cliente;
        this.nombre = nombre;
        this.categoria = categoria;
        this.responsable = responsable;
        this.fechaEntrega = fechaEntrega;
        this.totalContrato = totalContrato;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public Usuario getCliente() {
        return cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getResponsable() {
        return responsable;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public BigDecimal getTotalContrato() {
        return totalContrato;
    }

    public EstadoProyecto getEstado() {
        return estado;
    }
}
