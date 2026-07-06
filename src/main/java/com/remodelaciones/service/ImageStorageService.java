package com.remodelaciones.service;

import com.remodelaciones.domain.ImageAsset;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

/**
 * Maneja las imágenes guardándolas en disco, dentro del servidor.
 *
 * Reemplaza al antiguo FirebaseStorageService: ya no se sube nada a la nube,
 * todo queda en la carpeta configurada en "app.storage.local-path"
 * (por defecto "./uploads"), organizada por subcarpetas lógicas
 * (ej: "hero", "proyectos", "servicios").
 *
 * Las imágenes se sirven bajo el prefijo configurado en "app.storage.public-path"
 * (por defecto "/uploads"), mapeado en ProjectConfig hacia esa misma carpeta.
 */
@Service
public class ImageStorageService {

    @Value("${app.storage.local-path:./uploads}")
    private String basePath;

    @Value("${app.storage.public-path:/uploads}")
    private String publicPath;

    /**
     * Guarda un archivo dentro de una carpeta lógica (ej: "hero", "proyectos")
     * y devuelve la URL pública con la que se puede mostrar en las vistas.
     */
    public ImageAsset upload(MultipartFile file, String folder) throws IOException {
        String extension = getExtension(file.getOriginalFilename());
        String fileName = UUID.randomUUID() + extension;

        Path folderPath = resolveFolder(folder);
        Files.createDirectories(folderPath);

        Path destino = folderPath.resolve(fileName);
        try (InputStream inputStream = file.getInputStream()) {
            Files.copy(inputStream, destino, StandardCopyOption.REPLACE_EXISTING);
        }

        String relativeName = folder + "/" + fileName;
        return new ImageAsset(relativeName, buildPublicUrl(relativeName), folder);
    }

    /**
     * Lista todas las imágenes guardadas dentro de una carpeta lógica.
     */
    public List<ImageAsset> listByFolder(String folder) {
        List<ImageAsset> assets = new ArrayList<>();
        Path folderPath = resolveFolder(folder);

        if (!Files.isDirectory(folderPath)) {
            return assets;
        }

        try (Stream<Path> archivos = Files.list(folderPath)) {
            archivos.filter(Files::isRegularFile)
                    .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                    .forEach(path -> {
                        String relativeName = folder + "/" + path.getFileName();
                        assets.add(new ImageAsset(relativeName, buildPublicUrl(relativeName), folder));
                    });
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer la carpeta de imágenes: " + folderPath, e);
        }

        return assets;
    }

    /**
     * Elimina una imagen por su nombre relativo (el mismo que devuelve
     * ImageAsset.getFileName(), ej: "hero/archivo.jpg").
     */
    public boolean delete(String fileName) {
        Path path = Paths.get(basePath).resolve(fileName).normalize();
        try {
            return Files.deleteIfExists(path);
        } catch (IOException e) {
            return false;
        }
    }

    private Path resolveFolder(String folder) {
        return Paths.get(basePath).resolve(folder).normalize();
    }

    private String buildPublicUrl(String relativeName) {
        return publicPath + "/" + relativeName;
    }

    private String getExtension(String originalFilename) {
        if (originalFilename == null || !originalFilename.contains(".")) {
            return "";
        }
        return originalFilename.substring(originalFilename.lastIndexOf("."));
    }
}
