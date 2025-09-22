package com.luismontes.projects.dto.request;
//DTO con los criterios de busqueda
public record PersonajeSearchCriteria(
        String nombre,
        Integer edad,
        Double peso,
        Long peliculaSeriesId) {

}
