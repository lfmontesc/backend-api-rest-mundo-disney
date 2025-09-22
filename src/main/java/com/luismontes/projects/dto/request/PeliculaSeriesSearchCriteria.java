package com.luismontes.projects.dto.request;

/**
 *
 * @author lfmontesc
 */
public record PeliculaSeriesSearchCriteria(
        String titulo,
        Long generoId,
        String orden) {

}
