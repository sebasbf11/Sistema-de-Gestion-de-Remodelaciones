package com.remodelaciones.repository;

import com.remodelaciones.domain.SolicitudCotizacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudCotizacionRepository extends JpaRepository<SolicitudCotizacion, Long> {

    public SolicitudCotizacion save(SolicitudCotizacion solicitud);
}
