
package com.luismontes.projects.mapper;

import com.luismontes.projects.dto.request.SavePeliculaSeriesDto;
import com.luismontes.projects.persistence.entity.Genero;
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
@Mapper(
    componentModel = "spring", // genera un bean Spring (lo puedes @Autowired en tu servicio)
    // Si el origen trae null en alguna propiedad, NO sobreescribe el valor actual del destino.
    // Ojo: esto es especialmente útil en métodos de actualización con @MappingTarget.
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SavePeliculaSeriesMapper {
    
    // Mapeo principal: de DTO de entrada -> Entidad JPA
    @Mappings({
        // Ignora el id: en creación lo debe generar la BD (IDENTITY/SEQUENCE).
        @Mapping(target = "id", ignore = true),

        // Ignora 'imagen': su carga/guardado suele manejarse aparte (archivo/StorageService).
        @Mapping(target = "imagen", ignore = true),
        // Usamos el método auxiliar para mapear generoId → Genero
        @Mapping(source = "generoId", target = "genero", qualifiedByName = "mapGeneroFromId"),
        // Toma 'personajesIds' del DTO y lo mapea a 'personajes' de la entidad
        // usando el método auxiliar @Named("mapPersonajesFromIds").
        @Mapping(
            source = "personajesIds",
            target = "personajes",
            qualifiedByName = "mapPersonajesFromIds"
        )
    })
    PeliculaSeries toEntity(SavePeliculaSeriesDto save);
    
    
    // Genero desde su id
    @Named("mapGeneroFromId")
    default Genero mapGeneroFromId(Long generoId) {
        if (generoId == null) return null;
        return Genero.builder().id(generoId).build();
    }
    
    // Método auxiliar para transformar List<Long> -> List<Personaje> (solo con id)
    // Útil para setear relaciones ManyToMany/ManyToOne sin ir a la BD aquí.
    @Named("mapPersonajesFromIds")
    default List<Personaje> mapPersonajesFromIds(List<Long> personajesIds) {
        // Si el DTO no trae lista, regresamos lista vacía.
        // NOTA: en "crear" está ok; en "actualizar" esto podría VACÍAR la relación.
        // Si NO quieres vaciar en updates cuando venga null, mejor devuelve null (ver tips abajo).
        if (personajesIds == null) return Collections.emptyList();

        // Por cada id, construimos un Personaje con solo el id.
        // JPA entenderá que son referencias a entidades existentes.
        return personajesIds.stream()
                .map(id -> Personaje.builder().id(id).build())
                .toList();
    }
}

