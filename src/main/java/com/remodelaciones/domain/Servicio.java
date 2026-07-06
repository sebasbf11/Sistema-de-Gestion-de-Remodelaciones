/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.domain;

/**
 * Modelo simple para mostrar las tarjetas de "Nuestras Categorías" / Servicios.
 * @author Monica Aleman
 */

public class Servicio {

    private String nombre;
    private String descripcion;
    private String categoria;
    private String icono; // clase de bootstrap-icons
    private String imagenUrl;
    private boolean activo;

    public Servicio(String nombre, String descripcion, String categoria, String icono, String imagenUrl, boolean activo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.icono = icono;
        this.imagenUrl = imagenUrl;
        this.activo = activo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getIcono() {
        return icono;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public boolean isActivo() {
        return activo;
    }
}


