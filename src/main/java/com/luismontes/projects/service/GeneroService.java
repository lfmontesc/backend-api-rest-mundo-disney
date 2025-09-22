package com.luismontes.projects.service;

import com.luismontes.projects.dto.request.SaveGeneroDto;
import com.luismontes.projects.dto.response.GetGeneroDto;


public interface GeneroService {

    //LISTAR GENERO POR SU ID
    GetGeneroDto findGeneroById(Long id);
    
    //METODO PARA CREAR UN GENERO
    GetGeneroDto createGenero(SaveGeneroDto saveGeneroDto);
}
