
package com.luismontes.projects.dto.request;

import jakarta.validation.constraints.*;


import java.io.Serializable;
import java.time.LocalDate;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author lfmontesc
 */
public record UpdatePeliculaSeriesDto(

        MultipartFile imagen,  // Puede venir null o vacío

        // No se valida obligatorio en update, solo si viene se usará
        @Size(min = 4, max = 255, message = "{generic.size}")
        String titulo,
        
        @PastOrPresent(message = "{fecha_creacion.past_or_present}")
        LocalDate fechaCreacion,
        
        @Min(value = 1, message = "{calificacion.min}")
        @Max(value = 5, message = "{calificacion.max}")
        Integer calificacion,

        @Positive(message = "{generic.positive}")
        Long generoId // Puede venir null (mantiene el actual en BD)

) implements Serializable {}


