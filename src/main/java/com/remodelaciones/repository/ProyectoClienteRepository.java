package com.remodelaciones.repository;

import com.remodelaciones.domain.ProyectoCliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProyectoClienteRepository extends JpaRepository<ProyectoCliente, Long> {

    List<ProyectoCliente> findByClienteIdOrderByIdAsc(Long clienteId);

    Optional<ProyectoCliente> findFirstByClienteIdOrderByIdAsc(Long clienteId);

    public ProyectoCliente save(ProyectoCliente proyectoCliente);
}
