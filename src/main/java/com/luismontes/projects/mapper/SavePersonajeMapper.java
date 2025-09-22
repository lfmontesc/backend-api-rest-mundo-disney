package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.request.SavePersonajeDto;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import java.util.Collections;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 *
 * @author lfmontesc
 */
@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SavePersonajeMapper {

    // DTO entrada → Entidad
    @Mappings({
        @Mapping(target = "id", ignore = true),
        @Mapping(target = "imagen", ignore = true), // Se maneja aparte
        @Mapping(source = "peliculaSeriesIds", target = "peliculaSeries", qualifiedByName = "mapPeliculasFromIds")
    })
    Personaje toEntity(SavePersonajeDto save);

    // Métodos auxiliares
    @Named("mapPeliculasFromIds")
    default List<PeliculaSeries> mapPeliculasFromIds(List<Long> peliculasSeriesIds) {
        if (peliculasSeriesIds == null) return Collections.emptyList();
        return peliculasSeriesIds.stream()
                .map(id -> PeliculaSeries.builder().id(id).build())
                .toList();
    }
}
