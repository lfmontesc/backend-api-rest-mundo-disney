package com.luismontes.projects.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public record GetPeliculaSeriesDto(
        Long id,
        String imagen,
        String titulo,
        @JsonProperty("fecha_creacion") LocalDate fechaCreacion,
        Integer calificacion,
        @JsonProperty("genero_id") Long generoId,
        List<GetPersonaje> personajeList
) implements Serializable {

    public static record GetPersonaje(
            Long id,
            String imagen,
            String nombre,
            Integer edad,
            Double peso,
            String historia
    ) implements Serializable {}
}

