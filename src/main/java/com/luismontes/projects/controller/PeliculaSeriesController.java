package com.luismontes.projects.controller;

import com.luismontes.projects.dto.request.PeliculaSeriesSearchCriteria;
import com.luismontes.projects.dto.request.SavePeliculaSeriesDto;
import com.luismontes.projects.dto.request.UpdatePeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesDto;
import com.luismontes.projects.dto.response.GetPeliculaSeriesFilterDto;
import com.luismontes.projects.service.PeliculaSeriesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/movies")
public class PeliculaSeriesController {

    @Autowired
    PeliculaSeriesService peliculaSeriesService;

    //busqueda de peliculaSeries por filtro
    @GetMapping
    public ResponseEntity<List<GetPeliculaSeriesFilterDto>> findAll(
            @RequestParam(required = false, name = "name") String titulo,
            @RequestParam(required = false, name = "genre") Long generoId,
            @RequestParam(required = false, name = "order") String order
    ) {
        PeliculaSeriesSearchCriteria SearchCriteria = new PeliculaSeriesSearchCriteria(titulo, generoId, order);  
        List<GetPeliculaSeriesFilterDto> peliculaSeriesfilter = peliculaSeriesService.findAll(SearchCriteria);

        return ResponseEntity.ok(peliculaSeriesfilter);
    }

    //LISTAR DETALLE UNA PELICULA O SERIE  Y SUS PERSONAJES POR SU  ID
    @GetMapping(value = "/detail/{id}")
    public ResponseEntity<GetPeliculaSeriesDto> findPeliculaSeriesById(@PathVariable Long id) {

        return ResponseEntity.ok(peliculaSeriesService.findPeliculaSeriesById(id));
    }

    //CREAR UNA PELICULA O SERIE
    @PostMapping
    public ResponseEntity<GetPeliculaSeriesDto> createPeliculaSeries(
            @Valid @ModelAttribute SavePeliculaSeriesDto savePeliculaSeriesDto, HttpServletRequest request) {

        GetPeliculaSeriesDto peliculaSeriesCreado = peliculaSeriesService.createPeliculaSeries(savePeliculaSeriesDto);

        String baseUrl = request.getRequestURL().toString(); // OBTENEMOS LA URL BASE DE ESTE CONTROLADOR
        URI newLocation = URI.create(baseUrl + "/" + peliculaSeriesCreado.id());//CREAMOS LA URL DEL NUEVO RECURSO
        return ResponseEntity.created(newLocation).body(peliculaSeriesCreado);


    }

    //ACTUALIZAR PELICULA O SERIE
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GetPeliculaSeriesDto> updatePeliculaSeriesById(
            @PathVariable Long id,
            @Valid @ModelAttribute UpdatePeliculaSeriesDto updatePeliculaSeriesDto
    ) {

        GetPeliculaSeriesDto updatePeliculaSeries = peliculaSeriesService.updatePeliculaSeriesById(id, updatePeliculaSeriesDto);
        return ResponseEntity.ok(updatePeliculaSeries);

    }

    //ELIMINAR PELICULA O SERIE
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deletePeliculaSeriesById(@PathVariable Long id) {
        peliculaSeriesService.deletePeliculaSeriesById(id);
        return ResponseEntity.noContent().build();
    }

    //AGREGAR UN PERSONAJE A UNA PELICULA O SERIE
    @PostMapping("/{idMovie}/characters/{idCharacter}")
    public ResponseEntity<?> agregarPersonajeAlaPeliculaSeries(
            @PathVariable Long idMovie,
            @PathVariable Long idCharacter) {

        peliculaSeriesService.agregarPersonajeAlaPeliculaSeries(idMovie, idCharacter);
        return ResponseEntity.ok("Personaje agregado a la película");
    }

    //REMOVER UN PERSONAJE DE UNA PELICULA O SERIE
    @DeleteMapping("/{idMovie}/characters/{idCharacter}")
    public ResponseEntity<?> removerPersonajeDeUnaPeliculaSeries(
            @PathVariable Long idMovie,
            @PathVariable Long idCharacter) {

        GetPeliculaSeriesDto updatePeliculaSeriesDto = peliculaSeriesService.removerPersonajeDePeliculaSeries(idMovie, idCharacter);
        return ResponseEntity.ok("Personaje removido de la pelicula o serie");

    }

}
