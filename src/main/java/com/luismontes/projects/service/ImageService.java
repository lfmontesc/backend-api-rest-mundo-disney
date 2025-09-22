
package com.luismontes.projects.service;

import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author lfmontesc
 */
public interface ImageService {

    String guardarImagen(MultipartFile archivo);
    
    /**
     * Reemplaza una imagen existente por una nueva.
     * - Elimina la imagen anterior si existe.
     * - Guarda la nueva imagen.
     * - Retorna el nombre o ruta de la nueva imagen.
     */
    String actualizarImagen(String oldImage, MultipartFile newImage);
    
    void eliminarImagen(String nombreArchivo);
}
