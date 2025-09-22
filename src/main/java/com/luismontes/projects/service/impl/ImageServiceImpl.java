
package com.luismontes.projects.service.impl;

import com.luismontes.projects.service.ImageService;
import java.io.File;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author lfmontesc
 */
@Slf4j
@Service
public class ImageServiceImpl implements ImageService {

    private final String RUTA_IMAGENES = "uploads/";

    @Override
    public String guardarImagen(MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty()) {
            return null; // No guardar nada si no hay archivo
        }

//         if (!archivo.getContentType().startsWith("image/")) {
//            throw new ImageStorageException("Solo se permiten archivos de tipo imagen");
//        }
        try {
            // Crear carpeta si no existe
            File carpeta = new File(RUTA_IMAGENES);
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            String nombreArchivo = UUID.randomUUID() + "_" + archivo.getOriginalFilename();
            Path destino = Paths.get(RUTA_IMAGENES).resolve(nombreArchivo);
            Files.copy(archivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

            return nombreArchivo;
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar la imagen", e);
        }
    }

    @Override
    public String actualizarImagen(String oldImage, MultipartFile newImage) {
        // Eliminar imagen anterior si existe
        eliminarImagen(oldImage);

        // Guardar la nueva y devolver el nombre
        return guardarImagen(newImage);
    }

    @Override
    public void eliminarImagen(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            return;
        }

        File imagenFile = new File(RUTA_IMAGENES + nombreArchivo);
        if (imagenFile.exists()) {
            boolean deleted = imagenFile.delete();
            if (!deleted) {
                log.warn("No se pudo eliminar la imagen: {}", imagenFile.getAbsolutePath());
            }
        } else {
            log.warn("La imagen no existe en el disco: {}", imagenFile.getAbsolutePath());
        }
    }

}
