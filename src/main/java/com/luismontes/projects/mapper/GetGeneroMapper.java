
package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.response.GetGeneroDto;
import com.luismontes.projects.persistence.entity.Genero;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueMappingStrategy;

/**
 *
 * @author lfmontesc
 */
@Mapper(componentModel = "spring", nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface GetGeneroMapper {
    
    @Mapping(source = "peliculaSeries", target = "peliculaSeriesList")
    GetGeneroDto toDto(Genero genero);
    
    @Mapping(source = "genero.id", target = "generoId")
    GetGeneroDto.GetPeliculaSeries toDto(PeliculaSeries peliculaSeries);
    
    List<GetGeneroDto.GetPeliculaSeries> generoPeliculaSeriesToDtoList(List<PeliculaSeries> peliculaSeries);
    
}
