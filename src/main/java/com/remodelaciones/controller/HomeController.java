/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones.controller;
import com.remodelaciones.domain.ImageAsset;
import com.remodelaciones.service.ImageStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 *
 * @author sebas
 */
@Controller
public class HomeController {

    @Autowired
    private ImageStorageService imageStorageService;

    // URL de respaldo por si aún no has subido nada a la carpeta "hero"
    private static final String FALLBACK_HERO_URL = "/img/hero-interior.jpg";

    @GetMapping("/")
    public String index(Model model) {
        List<ImageAsset> heroImages = imageStorageService.listByFolder("hero");

        String heroImageUrl = heroImages.isEmpty()
                ? FALLBACK_HERO_URL
                : heroImages.get(0).getPublicUrl();

        model.addAttribute("heroImageUrl", heroImageUrl);
        return "index"; //Para llamar al index
    }
    
}
