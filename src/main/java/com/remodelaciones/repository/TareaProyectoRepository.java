package com.remodelaciones.repository;

import com.remodelaciones.domain.TareaProyecto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaProyectoRepository extends JpaRepository<TareaProyecto, Long> {

    List<TareaProyecto> findByProyectoIdOrderByOrdenAsc(Long proyectoId);

}

