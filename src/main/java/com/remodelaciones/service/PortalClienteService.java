package com.remodelaciones.service;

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
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PortalClienteService {

    private final ProyectoClienteRepository proyectoClienteRepository;
    private final TareaProyectoRepository tareaProyectoRepository;
    private final PagoRepository pagoRepository;

    public PortalClienteService(ProyectoClienteRepository proyectoClienteRepository,
                                TareaProyectoRepository tareaProyectoRepository,
                                PagoRepository pagoRepository) {
        this.proyectoClienteRepository = proyectoClienteRepository;
        this.tareaProyectoRepository = tareaProyectoRepository;
        this.pagoRepository = pagoRepository;
    }

    public Optional<PortalResumen> obtenerResumen(Long clienteId) {
        return Optional.of(construirResumenDemo());
    }

    private PortalResumen construirResumenDemo() {
        Usuario clienteDemo = new Usuario("Cliente Demo", "cliente@nextbuild.com", "-", RolUsuario.CLIENTE);
        ProyectoCliente proyecto = new ProyectoCliente(
                clienteDemo,
                "Remodelación de oficinas corporativas",
                "Oficinas",
                "Alejandro Martínez",
                LocalDate.now().plusMonths(1),
                new BigDecimal("1562500"),
                EstadoProyecto.EN_PROGRESO
        );

        List<TareaProyecto> tareas = new ArrayList<>();
        tareas.add(new TareaProyecto(proyecto, "Diseño y planos aprobados", EstadoTarea.COMPLETADA, 1));
        tareas.add(new TareaProyecto(proyecto, "Demolición y obra gris", EstadoTarea.COMPLETADA, 2));
        tareas.add(new TareaProyecto(proyecto, "Instalaciones eléctricas", EstadoTarea.EN_PROGRESO, 3));
        tareas.add(new TareaProyecto(proyecto, "Acabados", EstadoTarea.PENDIENTE, 4));
        tareas.add(new TareaProyecto(proyecto, "Entrega final", EstadoTarea.PENDIENTE, 5));

        List<Pago> pagos = new ArrayList<>();
        pagos.add(new Pago(proyecto, "Anticipo", new BigDecimal("625000"), LocalDate.now().minusMonths(2), EstadoPago.PAGADO));
        pagos.add(new Pago(proyecto, "Avance de obra", new BigDecimal("625000"), LocalDate.now().minusDays(15), EstadoPago.PAGADO));
        pagos.add(new Pago(proyecto, "Pago final", new BigDecimal("312500"), LocalDate.now().plusMonths(1), EstadoPago.PENDIENTE));

        BigDecimal pagado = pagos.stream()
                .filter(pago -> pago.getEstado() == EstadoPago.PAGADO)
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        int avance = calcularAvance(tareas);

        return new PortalResumen(proyecto, tareas, pagos, pagado, avance);
    }

    private int calcularAvance(List<TareaProyecto> tareas) {
        if (tareas.isEmpty()) {
            return 0;
        }
        long conAvance = tareas.stream()
                .filter(tarea -> tarea.getEstado() == EstadoTarea.COMPLETADA || tarea.getEstado() == EstadoTarea.EN_PROGRESO)
                .count();
        return BigDecimal.valueOf(conAvance)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(tareas.size()), 0, RoundingMode.HALF_UP)
                .intValue();
    }

    public static class PortalResumen {
        private final ProyectoCliente proyecto;
        private final List<TareaProyecto> tareas;
        private final List<Pago> pagos;
        private final BigDecimal pagado;
        private final int avance;

        public PortalResumen(ProyectoCliente proyecto, List<TareaProyecto> tareas, List<Pago> pagos,
                             BigDecimal pagado, int avance) {
            this.proyecto = proyecto;
            this.tareas = tareas;
            this.pagos = pagos;
            this.pagado = pagado;
            this.avance = avance;
        }

        public ProyectoCliente getProyecto() {
            return proyecto;
        }

        public List<TareaProyecto> getTareas() {
            return tareas;
        }

        public List<Pago> getPagos() {
            return pagos;
        }

        public BigDecimal getPagado() {
            return pagado;
        }

        public BigDecimal getPendiente() {
            return proyecto.getTotalContrato().subtract(pagado);
        }

        public int getAvance() {
            return avance;
        }
    }
}