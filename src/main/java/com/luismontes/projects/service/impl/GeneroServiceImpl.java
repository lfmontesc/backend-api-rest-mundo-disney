package com.luismontes.projects.service.impl;

import com.luismontes.projects.dto.request.SaveGeneroDto;
import com.luismontes.projects.dto.response.GetGeneroDto;
import com.luismontes.projects.exception.ImageStorageException;
import com.luismontes.projects.exception.ObjectNotFoundException;
import com.luismontes.projects.mapper.GetGeneroMapper;
import com.luismontes.projects.mapper.SaveGeneroMapper;
import com.luismontes.projects.persistence.entity.Genero;
import com.luismontes.projects.persistence.repository.GeneroCrudRepository;
import com.luismontes.projects.service.GeneroService;
import com.luismontes.projects.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class GeneroServiceImpl implements GeneroService {

    @Autowired
    GeneroCrudRepository generoCrudRepository;

    @Autowired
    SaveGeneroMapper saveGeneroMapper;

    @Autowired
    GetGeneroMapper getGeneroMapper;

    @Autowired
    ImageService imageService;

    //LISTAR DETALLE GENERO DTO POR ID
    @Transactional(readOnly = true)
    @Override
    public GetGeneroDto findGeneroById(Long id) {

        return getGeneroMapper.toDto(this.findGeneroEntidadById(id));
    }

    //CREO UN METODO PRIVADO QUE RETORNA UNA ENTIDAD GENERO POR EL ID
    @Transactional(readOnly = true)
    private Genero findGeneroEntidadById(Long id) {
        return generoCrudRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Genero", "id", String.valueOf(id)));

    }

    //METODO PARA CREAR UN GENERO
    @Transactional
    @Override
    public GetGeneroDto createGenero(SaveGeneroDto saveGeneroDto) {

        // DTO -> Entidad
        Genero generoEntity = saveGeneroMapper.toEntity(saveGeneroDto);

        //Guardar imagen si se envio
        try {
            String rutaImagen = imageService.guardarImagen(saveGeneroDto.imagen());
            generoEntity.setImagen(rutaImagen);
        } catch (Exception e) {
            // Cualquier error en guardar la imagen lo encapsulamos en nuestra excepción
            throw new ImageStorageException("No se pudo guardar la imagen del Genero", e);
        }
        //GUARDAR EN BD
        Genero generoGuardado = generoCrudRepository.save(generoEntity);

        //ENTIDAD -> DTO
        return getGeneroMapper.toDto(generoGuardado);

    }

}
