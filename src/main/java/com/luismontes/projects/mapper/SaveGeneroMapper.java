
package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.request.SaveGeneroDto;
import com.luismontes.projects.persistence.entity.Genero;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 *
 * @author lfmontesc
 */
@Mapper(
    componentModel = "spring", 
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SaveGeneroMapper {
    
    // Mapeo principal: de DTO de entrada -> Entidad JPA
    @Mappings({
        // Ignora el id: en creación lo debe generar la BD (IDENTITY/SEQUENCE).
        @Mapping(target = "id", ignore = true),

        // Ignora 'imagen': su carga/guardado suele manejarse aparte (archivo/StorageService).
        @Mapping(target = "imagen", ignore = true)
       
    })
    Genero toEntity(SaveGeneroDto save);
    
}
