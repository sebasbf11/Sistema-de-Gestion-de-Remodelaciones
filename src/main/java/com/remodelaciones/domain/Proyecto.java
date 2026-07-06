package com.remodelaciones.domain;

/**
 * Modelo solo para mostrar tarjetas en la galería de "Proyectos Realizados".
 */
public class Proyecto {

    private String titulo;
    private String ubicacion;
    private String anio;
    private String categoria; // Oficinas, Comercial, Cines, Residencial
    private String imagenUrl;

    public Proyecto(String titulo, String ubicacion, String anio, String categoria, String imagenUrl) {
        this.titulo = titulo;
        this.ubicacion = ubicacion;
        this.anio = anio;
        this.categoria = categoria;
        this.imagenUrl = imagenUrl;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getAnio() {
        return anio;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }
}
