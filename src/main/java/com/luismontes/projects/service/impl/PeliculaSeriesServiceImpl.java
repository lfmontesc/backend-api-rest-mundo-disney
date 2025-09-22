package com.luismontes.projects.service.impl;

import com.luismontes.projects.dto.request.PeliculaSeriesSearchCriteria;
import com.luismontes.projects.dto.request.SavePeliculaSeriesDto;
import com.luismontes.projects.dto.request.UpdatePeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesFilterDto;
import com.luismontes.projects.exception.AssociationNotFoundException;
import com.luismontes.projects.exception.DuplicateAssociationException;
import com.luismontes.projects.exception.ImageStorageException;
import com.luismontes.projects.exception.ObjectNotFoundException;
import com.luismontes.projects.mapper.GetPeliculaSeriesMapper;
import com.luismontes.projects.mapper.SavePeliculaSeriesMapper;

import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import com.luismontes.projects.persistence.repository.GeneroCrudRepository;
import com.luismontes.projects.persistence.repository.PeliculaSeriesCrudRepository;
import com.luismontes.projects.persistence.repository.PersonajeCrudRepository;
import com.luismontes.projects.persistence.specification.FindAllPeliculaSeriesSpecification;
import com.luismontes.projects.service.ImageService;
import com.luismontes.projects.service.PeliculaSeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Service
public class PeliculaSeriesServiceImpl implements PeliculaSeriesService {

    @Autowired
    PeliculaSeriesCrudRepository peliculaSeriesCrudRepository;

    @Autowired
    PersonajeCrudRepository personajeCrudRepository;

    @Autowired
    GeneroCrudRepository generoCrudRepository;

    @Autowired
    SavePeliculaSeriesMapper savePeliculaSeriesMapper;

    @Autowired
    GetPeliculaSeriesMapper getPeliculaSeriesMapper;

    @Autowired
    ImageService imageService;

    @Transactional(readOnly = true)
    @Override
    public List<GetPeliculaSeriesFilterDto> findAll(PeliculaSeriesSearchCriteria searchCriteria) {
        FindAllPeliculaSeriesSpecification peliculaSeriesSpecification = new FindAllPeliculaSeriesSpecification(searchCriteria);
        List<PeliculaSeries> entityPeliculaSeries = peliculaSeriesCrudRepository.findAll(peliculaSeriesSpecification);
        return getPeliculaSeriesMapper.peliculaSeriesToDtoListFilter(entityPeliculaSeries);
    }

    //CREO UN METODO PRIVADO QUE RETORNA UNA ENTIDAD PELICULASERIES POR EL ID
    @Transactional(readOnly = true)
    private PeliculaSeries findPeliculaSeriesEntidadById(Long id) {
        return peliculaSeriesCrudRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("pelicula o serie", "id", String.valueOf(id)));

    }

    //LISTAR DETALLE DE UNA PELICULASERIES DTO POR ID
    @Transactional(readOnly = true)
    @Override
    public GetPeliculaSeriesDto findPeliculaSeriesById(Long id) {
        return getPeliculaSeriesMapper.toDto(this.findPeliculaSeriesEntidadById(id));
    }

    //CREAR UN PELICULA O SERIE 
    @Transactional
    @Override
    public GetPeliculaSeriesDto createPeliculaSeries(SavePeliculaSeriesDto savePeliculaSeriesDto) {

        // Verificamos si el género con el id proporcionado existe en la base de datos
        generoCrudRepository.findById(savePeliculaSeriesDto.generoId())
                .orElseThrow(() -> new ObjectNotFoundException("Genero", "id", String.valueOf(savePeliculaSeriesDto.generoId())));

        // DTO -> Entidad
        PeliculaSeries peliculaSeriesEntity = savePeliculaSeriesMapper.toEntity(savePeliculaSeriesDto);

        //Guardar imagen si se envio
        try {
            String rutaImagen = imageService.guardarImagen(savePeliculaSeriesDto.imagen());
            peliculaSeriesEntity.setImagen(rutaImagen);
        } catch (Exception e) {
            // Cualquier error en guardar la imagen lo encapsulamos en nuestra excepción
            throw new ImageStorageException("No se pudo guardar la imagen de la pelicula o serie", e);

        }
        //Validar que los personajes existen
        List<Personaje> personajes = personajeCrudRepository.findAllById(savePeliculaSeriesDto.personajesIds());

        if (personajes.size() != savePeliculaSeriesDto.personajesIds().size()) {
            throw new ObjectNotFoundException("Personajes");
        }

        peliculaSeriesEntity.setPersonajes(personajes);

        //GUARDAR EN BD
        PeliculaSeries peliculaSeriesGuardado = peliculaSeriesCrudRepository.save(peliculaSeriesEntity);

        //ENTIDAD -> DTO
        return getPeliculaSeriesMapper.toDto(peliculaSeriesGuardado);

    }

    //ACTUALIZAR UNA PELICULA O SERIE
    @Transactional
    @Override
    public GetPeliculaSeriesDto updatePeliculaSeriesById(Long id, UpdatePeliculaSeriesDto updatePeliculaSeriesDto) {
        //OBTENGO LA PELICULA O SERIE DE LA BD Y SI NO EXISTE LANZO UNA EXCEPTION
        PeliculaSeries peliculaSeriesEntity = this.findPeliculaSeriesEntidadById(id);

        // --- MANEJO DEL GENERO ---
        if (updatePeliculaSeriesDto.generoId() != null) {

            // Verificamos si el género con el id proporcionado existe en la base de datos
            generoCrudRepository.findById(updatePeliculaSeriesDto.generoId())
                    .orElseThrow(() -> new ObjectNotFoundException(
                    "Genero",
                    "id",
                    String.valueOf(updatePeliculaSeriesDto.generoId())
            ));

        }

        // Si viene null → no tocamos el género actual
        // --- MANEJO DE CAMPOS DEL DTO ---
        getPeliculaSeriesMapper.updateEntity(updatePeliculaSeriesDto, peliculaSeriesEntity);

        // --- MANEJO DE IMAGEN ---
        if (updatePeliculaSeriesDto.imagen() != null && !updatePeliculaSeriesDto.imagen().isEmpty()) {

            String nuevaImagen = imageService.actualizarImagen(
                    peliculaSeriesEntity.getImagen(),
                    updatePeliculaSeriesDto.imagen()
            );

            peliculaSeriesEntity.setImagen(nuevaImagen);
        }
        // Persistir cambios
        return getPeliculaSeriesMapper.toDto(peliculaSeriesCrudRepository.save(peliculaSeriesEntity));

    }

    //ELIMINAR UNA PELICULA O SERIE POR SU ID
    @Transactional
    @Override
    public void deletePeliculaSeriesById(Long id) {
        // Buscar la película o serie en la BD, o lanzar excepción si no existe
        PeliculaSeries peliculaSeriesEntity = this.findPeliculaSeriesEntidadById(id);

        // Romper la relación entre esta película/serie y sus personajes asociados
        List<Personaje> personajeList = peliculaSeriesEntity.getPersonajes();
        for (Personaje personaje : personajeList) {
            personaje.getPeliculaSeries().remove(peliculaSeriesEntity);
            personajeCrudRepository.save(personaje); // guardar cambios en personaje
        }

        // Eliminar imagen física a través del servicio centralizado
        imageService.eliminarImagen(peliculaSeriesEntity.getImagen());

        // Eliminar la película/serie definitivamente de la base de datos
        peliculaSeriesCrudRepository.delete(peliculaSeriesEntity);
    }

    //AGREGAR UN PERSONAJE A UNA PELICULA O SERIE
    @Transactional
    @Override
    public GetPeliculaSeriesDto agregarPersonajeAlaPeliculaSeries(Long peliculaSeriesId, Long personajeId) {
        // Buscar la película por su ID
        PeliculaSeries peliculaSeries = peliculaSeriesCrudRepository.findById(peliculaSeriesId)
                .orElseThrow(() -> new ObjectNotFoundException("Pelicula o Serie", "id", String.valueOf(peliculaSeriesId)));

        // Buscar el personaje por su ID
        Personaje personaje = personajeCrudRepository.findById(personajeId)
                .orElseThrow(() -> new ObjectNotFoundException("Personaje", "id: ", String.valueOf(personajeId)));

        // verificar si ya está asociado
        if (peliculaSeries.getPersonajes().contains(personaje)) {
            throw new DuplicateAssociationException(
                    "El personaje con id " + personajeId + " ya está asociado a la película o serie con id " + peliculaSeriesId
            );
        }
        //Agregar el personaje a la lista de personajes de la película o serie
        peliculaSeries.getPersonajes().add(personaje);

        return getPeliculaSeriesMapper.toDto(peliculaSeriesCrudRepository.save(peliculaSeries));

    }

    //REMOVER PERSONAJE DE UNA PELICULA O SERIE
    @Transactional
    @Override
    public GetPeliculaSeriesDto removerPersonajeDePeliculaSeries(Long peliculaSeriesId, Long personajeId) {
        // 1. Buscar la película
        PeliculaSeries peliculaSeries = peliculaSeriesCrudRepository.findById(peliculaSeriesId)
                .orElseThrow(() -> new ObjectNotFoundException("Pelicula o Serie", "id", String.valueOf(peliculaSeriesId)));

        // 2. Buscar el personaje
        Personaje personaje = personajeCrudRepository.findById(personajeId)
                .orElseThrow(() -> new ObjectNotFoundException("Personaje", "id", String.valueOf(personajeId)));

        // 3. Verificar si el personaje está asociado a la película
        if (!peliculaSeries.getPersonajes().contains(personaje)) {
            throw new AssociationNotFoundException(
                    "El personaje con id " + personajeId + " no está asociado a la película o serie con id " + peliculaSeriesId
            );
        }

        // 4. Remover la asociación
        peliculaSeries.getPersonajes().remove(personaje);

        // 5. Guardar cambios y devolver el DTO actualizado
        return getPeliculaSeriesMapper.toDto(peliculaSeriesCrudRepository.save(peliculaSeries));
    }

}
