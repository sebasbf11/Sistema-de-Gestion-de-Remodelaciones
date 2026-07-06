/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.controller;

import com.remodelaciones.domain.ImageAsset;
import com.remodelaciones.domain.Proyecto;
import com.remodelaciones.domain.Servicio;
import com.remodelaciones.domain.Usuario;
import com.remodelaciones.service.AuthService;
import com.remodelaciones.service.ImageStorageService;
import com.remodelaciones.service.PortalClienteService;
import com.remodelaciones.service.SolicitudCotizacionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author Monica Aleman
 **/
@Controller
public class PagesController {

    @Autowired
    private ImageStorageService imageStorageService;

    @Autowired
    private SolicitudCotizacionService solicitudCotizacionService;

    @Autowired
    private AuthService authService;

    @Autowired
    private PortalClienteService portalClienteService;

    @GetMapping("/nosotros")
    public String nosotros() {
        return "nosotros";
    }

    //Consulta de servicios disponibles
    @GetMapping("/servicios")
    public String servicios(Model model) {
        model.addAttribute("servicios", buildServiciosDemo());
        return "servicios";
    }

    //Galería de trabajos realizados
    @GetMapping("/proyectos")
    public String proyectos(Model model) {
        List<Proyecto> proyectos = buildProyectosLocalesOFallback();
        model.addAttribute("proyectos", proyectos);
        return "proyectos";
    }

    //Solicitud de cotización
    @GetMapping("/cotizacion")
    public String cotizacion(Model model) {
        model.addAttribute("servicios", buildServiciosDemo());
        return "cotizacion";
    }

    @PostMapping("/cotizacion")
    public String guardarCotizacion(@RequestParam(required = false) String empresa,
                                    @RequestParam String contacto,
                                    @RequestParam String telefono,
                                    @RequestParam String correo,
                                    @RequestParam(required = false) String presupuesto,
                                    @RequestParam String categoria,
                                    @RequestParam String descripcion,
                                    @RequestParam(required = false) String fecha,
                                    RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("cotizacionGuardada", true);
        return "redirect:/cotizacion";
    }

    //Inicio de sesión
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Optional<Usuario> usuario = authService.autenticar(correo, password);
        if (usuario.isEmpty()) {
            redirectAttributes.addFlashAttribute("loginError", true);
            return "redirect:/login";
        }

        session.setAttribute("usuarioId", usuario.get().getId());
        session.setAttribute("usuarioNombre", usuario.get().getNombre());
        session.setAttribute("usuarioRol", usuario.get().getRol().name());
        return "redirect:/portal";
    }

    // Demo visual del portal del cliente
    @GetMapping("/portal")
    public String portal(HttpSession session, Model model) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        if (usuarioId == null) {
            return "redirect:/login";
        }

        model.addAttribute("usuarioNombre", session.getAttribute("usuarioNombre"));
        model.addAttribute("resumen", portalClienteService.obtenerResumen(usuarioId).orElse(null));
        return "portal";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    /**
     * Intenta traer imágenes reales subidas a la carpeta local "proyectos";
     * si no hay ninguna, usa fotos de ejemplo como respaldo.
     */
    private List<Proyecto> buildProyectosLocalesOFallback() {
        List<ImageAsset> imagenes = imageStorageService.listByFolder("proyectos");
        List<Proyecto> proyectos = new ArrayList<>();

        if (!imagenes.isEmpty()) {
            for (ImageAsset imagen : imagenes) {
                proyectos.add(new Proyecto(
                        "Proyecto realizado",
                        "",
                        "",
                        "Oficinas",
                        imagen.getPublicUrl()
                ));
            }
            return proyectos;
        }

        proyectos.add(new Proyecto("Oficinas corporativas", "San José", "2025", "Oficinas",
                "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Tienda Victoria's Secret", "Escazú", "2024", "Comercial",
                "https://images.unsplash.com/photo-1441986300917-64674bd600d8?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Cinemas", "San José", "2024", "Cines",
                "https://images.unsplash.com/photo-1489599809505-f8f0e0e0e0e5?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Tienda Carolina Herrera", "Escazú", "2024", "Comercial",
                "https://images.unsplash.com/photo-1441984904996-e0b6ba687e04?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Oficinas corporativas", "San José", "2023", "Oficinas",
                "https://images.unsplash.com/photo-1524758631624-e2822e304c36?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Oficinas Microsoft", "San José", "2022", "Oficinas",
                "https://images.unsplash.com/photo-1497366811353-6870744d04b2?auto=format&fit=crop&w=800&q=80"));
        proyectos.add(new Proyecto("Residencia moderna", "Santa Ana", "2023", "Residencial",
                "https://images.unsplash.com/photo-1493809842364-78817add7ffb?auto=format&fit=crop&w=800&q=80"));
        return proyectos;
    }

    private List<Servicio> buildServiciosDemo() {
        List<Servicio> servicios = new ArrayList<>();
        servicios.add(new Servicio(
                "Remodelación de oficinas",
                "Rediseñamos espacios de trabajo para hacerlos más funcionales, cómodos y productivos.",
                "Oficinas",
                "bi-building",
                "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=600&q=80",
                true
        ));
        servicios.add(new Servicio(
                "Remodelación comercial",
                "Renovamos tiendas y locales comerciales para mejorar la experiencia de tus clientes.",
                "Comercial",
                "bi-shop",
                "https://images.unsplash.com/photo-1441986300917-64674bd600d8?auto=format&fit=crop&w=600&q=80",
                true
        ));
        servicios.add(new Servicio(
                "Remodelación de cines",
                "Adaptamos salas de cine y auditorios con acabados y tecnología a la medida.",
                "Cines",
                "bi-film",
                "https://images.unsplash.com/photo-1489599809505-f8f0e0e0e0e5?auto=format&fit=crop&w=600&q=80",
                true
        ));
        servicios.add(new Servicio(
                "Remodelación residencial",
                "Transformamos casas y apartamentos con soluciones integrales de diseño y construcción.",
                "Residencial",
                "bi-house-door",
                "https://images.unsplash.com/photo-1493809842364-78817add7ffb?auto=format&fit=crop&w=600&q=80",
                true
        ));
        return servicios;
    }

    private BigDecimal parseBigDecimal(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return new BigDecimal(value.trim());
    }

    private LocalDate parseLocalDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return LocalDate.parse(value);
    }
}

