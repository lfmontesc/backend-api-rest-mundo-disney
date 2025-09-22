package com.luismontes.projects.controller;

import com.luismontes.projects.dto.request.SaveGeneroDto;
import com.luismontes.projects.dto.response.GetGeneroDto;
import com.luismontes.projects.service.GeneroService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("genre")
public class GeneroController {

    @Autowired
    GeneroService generoService;
    
      //LISTAR DETALLE GENERO  Y SUS PELICULAS O SERIES POR SU  ID
    @GetMapping(value = "/detail/{id}")
    public ResponseEntity<GetGeneroDto> findGeneroById(@PathVariable Long id) {

        return ResponseEntity.ok(generoService.findGeneroById(id));
    }

    //CREAR UN GENERO
    @PostMapping
    public ResponseEntity<GetGeneroDto> createGenero(
            @Valid @ModelAttribute SaveGeneroDto saveGeneroDto, HttpServletRequest request) {

        GetGeneroDto generoCreado = generoService.createGenero(saveGeneroDto);

        String baseUrl = request.getRequestURL().toString(); // OBTENEMOS LA URL BASE DE ESTE CONTROLADOR
        URI newLocation = URI.create(baseUrl + "/" + generoCreado.id());//CREAMOS LA URL DEL NUEVO RECURSO

        return ResponseEntity.created(newLocation).body(generoCreado);

    }
}
