package com.luismontes.projects.dto.request;

import jakarta.validation.constraints.*;

import java.io.Serializable;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;


public record SavePersonajeDto(
        MultipartFile imagen, // Imagen opcional
        @Size(min = 4, max = 255, message = "{generic.size}")
        @NotBlank(message = "{generic.notblank}")
        String nombre,
        @Min(value = 0, message = "{edad.min}")
        @Max(value = 125, message = "{edad.max}")
        Integer edad,
        @Positive(message = "{peso.positive}")
        @NotNull(message = "{generic.notnull}")
        Double peso,
        @Size(max = 1000, message = "{historia.size}")
        String historia,
        List<Long> peliculaSeriesIds // Opcional
        

) implements Serializable {}
