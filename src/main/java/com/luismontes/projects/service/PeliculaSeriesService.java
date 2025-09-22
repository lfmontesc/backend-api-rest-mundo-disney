package com.luismontes.projects.service;

import com.luismontes.projects.dto.request.PeliculaSeriesSearchCriteria;
import com.luismontes.projects.dto.request.SavePeliculaSeriesDto;
import com.luismontes.projects.dto.request.UpdatePeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesFilterDto;



import java.util.List;

public interface PeliculaSeriesService {

    //LISTAR TODAS LAS PELICULAS O SERIES Y BUSCAR POR FILTRO
    List<GetPeliculaSeriesFilterDto> findAll(PeliculaSeriesSearchCriteria searchCriteria );

    //LISTAR PELICULA-SERIES POR SU ID
    GetPeliculaSeriesDto findPeliculaSeriesById(Long id);

    //METODO PARA CREAR UNA PELICULA-SERIES
    GetPeliculaSeriesDto createPeliculaSeries(SavePeliculaSeriesDto savePeliculaSeriesDto);

    //METODO PARA ACTUALIZAR UNA PELICULA-SERIES POR ID Y PASANDOLE LA ENTIDAD
    GetPeliculaSeriesDto updatePeliculaSeriesById(Long id, UpdatePeliculaSeriesDto updatePeliculaSeriesDto);

    //METODO PARA ELIMINAR UNA PELICULA-SERIES POR ID
    void deletePeliculaSeriesById(Long id);

    //METODO PARA AGREGAR UN PERSONAJE A UNA PELICULA O SERIE
    GetPeliculaSeriesDto agregarPersonajeAlaPeliculaSeries(Long peliculaSeriesId, Long personajeId);

    //METODO PARA REMOVER UN PERSONAJE DE UNA PELICULA O SERIE
    GetPeliculaSeriesDto removerPersonajeDePeliculaSeries(Long peliculaSeriesId, Long personajeId);


}
