package com.luismontes.projects.dto.request;



import jakarta.validation.constraints.*;


import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public record SavePeliculaSeriesDto(

        //@Pattern(regexp = "^(http(s?):/.*|/.*)$", message = "{imagen.url.invalid}")
        MultipartFile imagen,

        @Size(min = 4, max = 255, message = "{generic.size}")
        @NotBlank(message = "{generic.notblank}")
        String titulo,

        //@JsonProperty(value ="fecha_creacion")// pendiente investigar
        @PastOrPresent(message = "{fecha_creacion.past_or_present}")
        LocalDate fechaCreacion,
        
        @Min(value = 1, message = "{calificacion.min}")
        @Max(value = 5, message = "{calificacion.max}")
        Integer calificacion,

        //@JsonProperty(value = "genero_id")
        @NotNull(message = "{generic.notnull}")       
        Long generoId,
        
       @NotNull(message = "{generic.notnull}")
       @NotEmpty(message = "{personajes_ids.notempty}")
        List<Long> personajesIds

) implements Serializable {}



