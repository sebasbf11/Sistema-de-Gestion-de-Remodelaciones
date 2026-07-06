/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.remodelaciones;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
/**
 *
 * @author sebas
 */
@Configuration
public class ProjectConfig implements WebMvcConfigurer {

    @Value("${app.storage.local-path:./uploads}")
    private String storageLocalPath;

    @Value("${app.storage.public-path:/uploads}")
    private String storagePublicPath;

    // Expone la carpeta local de imágenes (antes en Firebase Storage) como
    // recursos estáticos, para que las URLs guardadas en ImageAsset funcionen
    // igual que antes (ej: GET /uploads/hero/archivo.jpg).
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String location = "file:" + new File(storageLocalPath).getAbsolutePath() + File.separator;
        registry.addResourceHandler(storagePublicPath + "/**")
                .addResourceLocations(location);
    }
}
