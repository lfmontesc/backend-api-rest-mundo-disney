package com.luismontes.projects.dto.response;

import com.fasterxml.jackson.annotation.*;


import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public record GetPersonajeDto(
        Long id,
        String imagen,
        String nombre,
        Integer edad,
        Double peso,
        String historia,
        List<GetPeliculaSeries> peliculaSeriesList
) implements Serializable {

    public static record GetPeliculaSeries(
            Long id,
            String imagen,
            String titulo,
            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
            @JsonProperty(value = "fecha_creacion")
            LocalDate fechaCreacion,
            Integer calificacion,
            @JsonProperty(value = "genero_id")
            Long generoId) implements Serializable {

    }
}


