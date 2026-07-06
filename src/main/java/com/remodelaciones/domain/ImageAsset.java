package com.remodelaciones.domain;

/**
 * Representa una imagen subida por el usuario y guardada en el servidor,
 * lista para usarse en las vistas (Thymeleaf) o en una API.
 */
public class ImageAsset {

    private String fileName;   // nombre dentro del bucket, ej: remodelaciones/hero/xxxx.jpg
    private String publicUrl;  // URL pública para usar en <img src="..."> o CSS
    private String folder;     // carpeta lógica, ej: "hero", "proyectos", "servicios"

    public ImageAsset() {
    }

    public ImageAsset(String fileName, String publicUrl, String folder) {
        this.fileName = fileName;
        this.publicUrl = publicUrl;
        this.folder = folder;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getPublicUrl() {
        return publicUrl;
    }

    public void setPublicUrl(String publicUrl) {
        this.publicUrl = publicUrl;
    }

    public String getFolder() {
        return folder;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }
}
