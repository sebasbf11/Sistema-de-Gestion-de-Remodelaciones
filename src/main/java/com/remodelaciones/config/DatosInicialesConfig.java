/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.config;

import com.remodelaciones.domain.EstadoPago;
import com.remodelaciones.domain.EstadoProyecto;
import com.remodelaciones.domain.EstadoTarea;
import com.remodelaciones.domain.Pago;
import com.remodelaciones.domain.ProyectoCliente;
import com.remodelaciones.domain.RolUsuario;
import com.remodelaciones.domain.TareaProyecto;
import com.remodelaciones.domain.Usuario;
import com.remodelaciones.repository.PagoRepository;
import com.remodelaciones.repository.ProyectoClienteRepository;
import com.remodelaciones.repository.TareaProyectoRepository;
import com.remodelaciones.repository.UsuarioRepository;
import com.remodelaciones.service.PasswordService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
/**
 *
 * @author Monica Aleman
 */

@Configuration
public class DatosInicialesConfig {

    @Bean
    CommandLineRunner cargarDatosDemo(UsuarioRepository usuarioRepository,
                                      ProyectoClienteRepository proyectoRepository,
                                      TareaProyectoRepository tareaRepository,
                                      PagoRepository pagoRepository,
                                      PasswordService passwordService) {
        return args -> {
            if (usuarioRepository.findByCorreoIgnoreCase("cliente@nextbuild.com").isPresent()) {
                return;
            }

            Usuario cliente = usuarioRepository.save(new Usuario(
                    "Cliente Demo",
                    "cliente@nextbuild.com",
                    passwordService.hash("123456"),
                    RolUsuario.CLIENTE
            ));

            ProyectoCliente proyecto = proyectoRepository.save(new ProyectoCliente(
                    cliente,
                    "Remodelacion de oficina corporativa",
                    "Oficinas",
                    "Alejandro Martinez",
                    LocalDate.of(2026, 5, 12),
                    new BigDecimal("1562500"),
                    EstadoProyecto.EN_PROGRESO
            ));

            tareaRepository.save(new TareaProyecto(proyecto, "Demolicion", EstadoTarea.COMPLETADA, 1));
            tareaRepository.save(new TareaProyecto(proyecto, "Instalacion electrica", EstadoTarea.COMPLETADA, 2));
            tareaRepository.save(new TareaProyecto(proyecto, "Piso ceramico", EstadoTarea.COMPLETADA, 3));
            tareaRepository.save(new TareaProyecto(proyecto, "Pintura", EstadoTarea.EN_PROGRESO, 4));
            tareaRepository.save(new TareaProyecto(proyecto, "Acabados", EstadoTarea.PENDIENTE, 5));

            pagoRepository.save(new Pago(proyecto, "Anticipo inicial", new BigDecimal("500000"), LocalDate.of(2025, 7, 15), EstadoPago.PAGADO));
            pagoRepository.save(new Pago(proyecto, "Primer pago parcial", new BigDecimal("500000"), LocalDate.of(2025, 8, 15), EstadoPago.PAGADO));
            pagoRepository.save(new Pago(proyecto, "Segundo pago parcial", new BigDecimal("250000"), LocalDate.of(2025, 10, 15), EstadoPago.PAGADO));
            pagoRepository.save(new Pago(proyecto, "Pago final", new BigDecimal("312500"), LocalDate.of(2025, 11, 15), EstadoPago.PENDIENTE));
        };
    }
}


