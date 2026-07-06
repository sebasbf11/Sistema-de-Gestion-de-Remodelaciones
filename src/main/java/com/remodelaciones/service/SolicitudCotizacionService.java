/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.service;

import com.remodelaciones.domain.SolicitudCotizacion;
import com.remodelaciones.repository.SolicitudCotizacionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
/**
 *
 * @author Monica Aleman
 */

@Service
public class SolicitudCotizacionService {

    private final SolicitudCotizacionRepository solicitudCotizacionRepository;

    public SolicitudCotizacionService(SolicitudCotizacionRepository solicitudCotizacionRepository) {
        this.solicitudCotizacionRepository = solicitudCotizacionRepository;
    }

    public SolicitudCotizacion crear(String empresa, String contacto, String telefono, String correo,
                                     BigDecimal presupuesto, String categoria, String descripcion,
                                     LocalDate fechaTentativa) {
        SolicitudCotizacion solicitud = new SolicitudCotizacion(
                empresa, contacto, telefono, correo, presupuesto, categoria, descripcion, fechaTentativa
        );
        return solicitudCotizacionRepository.save(solicitud);
    }
}



