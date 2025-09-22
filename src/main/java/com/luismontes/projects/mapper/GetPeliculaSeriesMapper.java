package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.request.SavePeliculaSeriesDto;
import com.luismontes.projects.dto.request.UpdatePeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesFilterDto;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import com.luismontes.projects.persistence.entity.Genero;
import java.util.List;
import org.mapstruct.BeanMapping;
import org.mapstruct.Condition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValueMappingStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 *
 * @author lfmontesc
 */
@Mapper(componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT,
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface GetPeliculaSeriesMapper {

    @Mapping(source = "genero.id", target = "generoId")
    @Mapping(source = "personajes", target = "personajeList")
    GetPeliculaSeriesDto toDto(PeliculaSeries peliculaSerie);

    List<GetPeliculaSeriesDto> peliculaSeriesToDtoList(List<PeliculaSeries> peliculaSeries);

    List<GetPeliculaSeriesFilterDto> peliculaSeriesToDtoListFilter(List<PeliculaSeries> peliculaSeries);

    GetPeliculaSeriesDto.GetPersonaje peliculaSeriesPersonajetoDto(Personaje personaje);

    List<GetPeliculaSeriesDto.GetPersonaje> peliculaSeriesPersonajeToDtoList(List<Personaje> personajes);

    //Actualizar un peliculaSerie existente con datos del Dto de peticion
    //ignora los null en updates para no borrar valores existentes
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "imagen", ignore = true) // no se actualiza aquí
    @Mapping(source = "generoId", target = "genero", qualifiedByName = "mapGeneroFromId")
    //Nuevo método para actualizar entidad existente
    void updateEntity(UpdatePeliculaSeriesDto dto, @MappingTarget PeliculaSeries entity);

    @Named("mapGeneroFromId")
    default Genero mapGeneroFromId(Long generoId) {
        if (generoId == null) {
            return null; //// no toca el género si viene null
        }
        return Genero.builder().id(generoId).build();
    }
    
    /// Evita sobrescribir Strings vacíos o con solo espacios
    @Condition
    default boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }
}
