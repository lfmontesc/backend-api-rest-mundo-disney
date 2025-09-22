package com.luismontes.projects.service.impl;


import com.luismontes.projects.dto.request.PersonajeSearchCriteria;
import com.luismontes.projects.dto.request.SavePersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeFilterDto;
import com.luismontes.projects.exception.ImageStorageException;
import com.luismontes.projects.exception.ObjectNotFoundException;
import com.luismontes.projects.mapper.GetPersonajeMapper;
import com.luismontes.projects.mapper.SavePersonajeMapper;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import com.luismontes.projects.persistence.repository.PeliculaSeriesCrudRepository;
import com.luismontes.projects.persistence.repository.PersonajeCrudRepository;
import com.luismontes.projects.persistence.specification.FindAllPersonajesSpecification;
import com.luismontes.projects.service.ImageService;
import com.luismontes.projects.service.PersonajeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Transactional
@Service
public class PersonajeServiceImpl implements PersonajeService {

    @Autowired
    PersonajeCrudRepository personajeCrudRepository;

    @Autowired
    PeliculaSeriesCrudRepository peliculaSeriesCrudRepository;

    @Autowired
    SavePersonajeMapper savePersonajeMapper;

    @Autowired
    GetPersonajeMapper getPersonajeMapper;

    @Autowired
    ImageService imageService;
    
    
    @Override
    public List<GetPersonajeFilterDto> findAll(PersonajeSearchCriteria searchCriteria) {
        FindAllPersonajesSpecification personajeSpecification = new FindAllPersonajesSpecification(searchCriteria);
        List<Personaje> entityPersonajes = personajeCrudRepository.findAll(personajeSpecification);
        return getPersonajeMapper.personajesToDtoListFilter(entityPersonajes);
        
    }

    //CREO UN METODO PRIVADO QUE RETORNA UNA ENTIDAD PERSONAJE POR EL ID
    @Transactional(readOnly = true)
    private Personaje findPersonajeEntidadById(Long id) {
        return personajeCrudRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Personaje", "id", String.valueOf(id)));

    }

    //LISTAR DETALLE DE UN PERSONAJE DTO POR ID
    @Transactional(readOnly = true)
    @Override
    public GetPersonajeDto findPersonajeById(Long id) {

        return getPersonajeMapper.toDto(this.findPersonajeEntidadById(id));

    }

    //CREAR UN PERSONAJE
    @Transactional
    @Override
    public GetPersonajeDto createPersonaje(SavePersonajeDto savePersonajeDto) {
        // DTO → Entidad
        Personaje personaje = savePersonajeMapper.toEntity(savePersonajeDto);

        // Guardar imagen si se envió
        try {
            String rutaImagen = imageService.guardarImagen(savePersonajeDto.imagen());
            personaje.setImagen(rutaImagen);
        } catch (Exception e) {
            // Cualquier error en guardar la imagen lo encapsulamos en nuestra excepción
            throw new ImageStorageException("No se pudo guardar la imagen del personaje", e);
        }

        // Validar películas relacionadas
        if (savePersonajeDto.peliculaSeriesIds() != null && !savePersonajeDto.peliculaSeriesIds().isEmpty()) {
            List<PeliculaSeries> peliculaSeries = peliculaSeriesCrudRepository.findAllById(savePersonajeDto.peliculaSeriesIds());

            if (peliculaSeries.size() != savePersonajeDto.peliculaSeriesIds().size()) {
                throw new ObjectNotFoundException("películas");
            }
            personaje.setPeliculaSeries(peliculaSeries);
        }

        // Guardar en BD
        Personaje personajeGuardado = personajeCrudRepository.save(personaje);

        // Entidad → DTO
        return getPersonajeMapper.toDto(personajeGuardado);
    }

    @Transactional
    @Override
    public GetPersonajeDto updatePersonajeById(Long id, SavePersonajeDto savePersonajeDto) {
        //OBTENGO EL PERSONAJE DE LA BASE DE DATOS SI NO EXISTE MANDO UNA EXCEPTION
        Personaje entityPersonaje = this.findPersonajeEntidadById(id);

        getPersonajeMapper.updateEntity(savePersonajeDto, entityPersonaje);

        // Imagen (si llegó)
        if (savePersonajeDto.imagen() != null && !savePersonajeDto.imagen().isEmpty()) {
            String rutaImagen = imageService.guardarImagen(savePersonajeDto.imagen());
            entityPersonaje.setImagen(rutaImagen);
        }

//        // Relaciones (si llegaron)- las peliculas no se actualizan
//        if (savePersonajeDto.peliculaSeriesIds() != null && !savePersonajeDto.peliculaSeriesIds().isEmpty()) {
//            entityPersonaje.setPeliculaSeries(peliculaSeriesCrudRepository.findAllById(savePersonajeDto.peliculaSeriesIds()));
//        } 

        //persitir los caambios
        return getPersonajeMapper.toDto(personajeCrudRepository.save(entityPersonaje));

    }

    @Transactional
    @Override
    public void deletePersonajeById(Long id) {
        //BUSCAMOS EL PERSONAJE EN LA BASE DE DATOS QUE SE VA A ELIMINAR Y SI NO SE ENCUENTRA SE MANDA UNA EXCEPCION
        Personaje personajeEntity = this.findPersonajeEntidadById(id);
        // Primero recorremos todas las películas y eliminamos las relaciones con el personaje
        List<PeliculaSeries> peliculaSeriesList = personajeEntity.getPeliculaSeries();

        for (PeliculaSeries peliculaSerie : peliculaSeriesList) {
            peliculaSerie.getPersonajes().remove(personajeEntity);
            peliculaSeriesCrudRepository.save(peliculaSerie);
        }
        // Finalmente, eliminamos el personaje
        personajeCrudRepository.delete(personajeEntity);
    }

    

}
