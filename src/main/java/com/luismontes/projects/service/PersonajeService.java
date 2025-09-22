package com.luismontes.projects.service;


import com.luismontes.projects.dto.request.PersonajeSearchCriteria;
import com.luismontes.projects.dto.request.SavePersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeFilterDto;



import java.util.List;

public interface PersonajeService {

    //LISTAR TODOS LOS PERSONAJES Y BUSCAR POR FILTRO
    List<GetPersonajeFilterDto> findAll(PersonajeSearchCriteria searchCriteria);

    //LISTAR DETALLE DE UN PERSONAJE DTO POR ID
    GetPersonajeDto findPersonajeById(Long id);

    //METODO PARA CREAR UN PERSONAJE
    GetPersonajeDto createPersonaje(SavePersonajeDto personaje);

    //METODO PARA ACTUALIZAR UN PERSONAJE POR ID Y PASANDOLE LA ENTIDAD
    GetPersonajeDto updatePersonajeById(Long id, SavePersonajeDto savePersonajeDto);

    //METODO PARA ELIMINAR UN PERSONAJE POR ID
    void deletePersonajeById(Long id);

}
