package com.remodelaciones.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes_cotizacion")
public class SolicitudCotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String empresa;

    @Column(nullable = false)
    private String contacto;

    @Column(nullable = false)
    private String telefono;

    @Column(nullable = false)
    private String correo;

    private BigDecimal presupuesto;

    @Column(nullable = false)
    private String categoria;

    @Column(nullable = false, length = 1200)
    private String descripcion;

    private LocalDate fechaTentativa;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoSolicitud estado;

    @Column(nullable = false)
    private LocalDateTime creadaEn;

    protected SolicitudCotizacion() {
    }

    public SolicitudCotizacion(String empresa, String contacto, String telefono, String correo,
                               BigDecimal presupuesto, String categoria, String descripcion,
                               LocalDate fechaTentativa) {
        this.empresa = empresa;
        this.contacto = contacto;
        this.telefono = telefono;
        this.correo = correo;
        this.presupuesto = presupuesto;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.fechaTentativa = fechaTentativa;
        this.estado = EstadoSolicitud.PENDIENTE;
        this.creadaEn = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getContacto() {
        return contacto;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }
}