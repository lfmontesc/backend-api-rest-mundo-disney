package com.luismontes.projects.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.time.LocalDate;


public record GetPeliculaSeriesFilterDto(
        String imagen,
        String titulo,
        @JsonProperty(value = "fecha_creacion")
        LocalDate fechaCreacion) implements Serializable {

}
