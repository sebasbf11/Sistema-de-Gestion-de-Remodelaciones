 package com.remodelaciones.controller;

import com.remodelaciones.domain.ImageAsset;
import com.remodelaciones.service.ImageStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    @Autowired
    private ImageStorageService imageStorageService;

    @PostMapping("/upload")
    public ResponseEntity<?> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", defaultValue = "general") String folder) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "El archivo está vacío"));
        }

        try {
            ImageAsset asset = imageStorageService.upload(file, folder);
            return ResponseEntity.ok(asset);
        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "No se pudo subir la imagen: " + e.getMessage()));
        }
    }

    @GetMapping("/{folder}")
    public ResponseEntity<List<ImageAsset>> listByFolder(@PathVariable String folder) {
        return ResponseEntity.ok(imageStorageService.listByFolder(folder));
    }

    @DeleteMapping
    public ResponseEntity<?> delete(@RequestParam String fileName) {
        boolean deleted = imageStorageService.delete(fileName);
        if (deleted) {
            return ResponseEntity.ok(Map.of("deleted", true));
        }
        return ResponseEntity.status(404).body(Map.of("deleted", false, "message", "No existe: " + fileName));
    }
}
