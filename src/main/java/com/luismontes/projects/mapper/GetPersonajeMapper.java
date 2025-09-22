package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.request.SavePersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeFilterDto;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface GetPersonajeMapper {

    @Mapping(source = "peliculaSeries", target = "peliculaSeriesList")
    GetPersonajeDto toDto(Personaje personaje);

    List<GetPersonajeDto> personajesToDtoList(List<Personaje> personajes);
    
    List<GetPersonajeFilterDto> personajesToDtoListFilter(List<Personaje> personajes);

    @Mapping(source = "genero.id", target = "generoId")
    GetPersonajeDto.GetPeliculaSeries toDto(PeliculaSeries pelicula);

    List<GetPersonajeDto.GetPeliculaSeries> personajePeliculaSeriesToDtoList(List<PeliculaSeries> peliculas);
    
    //Actualizar un personaje existente con datos de SavePersonajeDto
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "imagen", ignore = true) // no se actualiza aquí
    @Mapping(target = "peliculaSeries", ignore = true) // se actualiza en servicio
    void updateEntity(SavePersonajeDto dto, @MappingTarget Personaje entity);//Nuevo método para actualizar entidad existente
    
}


