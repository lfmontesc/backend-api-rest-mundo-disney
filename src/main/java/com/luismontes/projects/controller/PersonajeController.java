package com.luismontes.projects.controller;


import com.luismontes.projects.dto.request.PersonajeSearchCriteria;
import com.luismontes.projects.dto.request.SavePersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeDto;
import com.luismontes.projects.dto.response.GetPersonajeFilterDto;
import com.luismontes.projects.service.PersonajeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/characters")
public class PersonajeController {

    @Autowired
    PersonajeService personajeService;

    //busqueda de personajes por filtro
    @GetMapping
    public ResponseEntity<List<GetPersonajeFilterDto>> findAll(
            @RequestParam(required = false, name = "name") String nombre,
            @RequestParam(required = false, name = "age") Integer edad,
            @RequestParam(required = false, name = "weight") Double peso,
            @RequestParam(required = false, name = "movies") Long peliculaSeriesId
    ) {
        PersonajeSearchCriteria searchCriteria = new PersonajeSearchCriteria(nombre, edad, peso, peliculaSeriesId); 
        List<GetPersonajeFilterDto> personajesFilter = personajeService.findAll(searchCriteria);

        
        return ResponseEntity.ok(personajesFilter);
    }

    //LISTAR DETALLE DE PERSONAJE Y SUS PELICULAS O SERIES POR SU A ID
    @GetMapping(value = "/detail/{id}")
    public ResponseEntity<GetPersonajeDto> findPersonajeById(@PathVariable Long id) {

        return ResponseEntity.ok(personajeService.findPersonajeById(id));

    }

    //CREAR UN PERSONAJE
   @PostMapping
    public ResponseEntity<GetPersonajeDto> createPersonaje(
            @Valid @ModelAttribute SavePersonajeDto savePersonajeDto, HttpServletRequest request) {

        GetPersonajeDto personajeCreado = personajeService.createPersonaje(savePersonajeDto);

        String baseUrl = request.getRequestURL().toString(); // OBTENEMOS LA URL BASE DE ESTE CONTROLADOR
        URI newLocation = URI.create(baseUrl + "/" + personajeCreado.id());//CREAMOS LA URL DEL NUEVO RECURSO
        return ResponseEntity.created(newLocation).body(personajeCreado);
    }

//ACTUALIZAR UN PERSONAJE
    @PutMapping(value = "/{id}")
    public ResponseEntity<GetPersonajeDto> updatePersonajeById(@PathVariable Long id,
            @RequestBody SavePersonajeDto savePersonajeDto) {

        GetPersonajeDto updatePersonaje = personajeService.updatePersonajeById(id, savePersonajeDto);
        return ResponseEntity.ok(updatePersonaje);

    }

    //ELIMINAR PERSONAJE POR SU ID
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deletePersonajeById(@PathVariable Long id) {

        personajeService.deletePersonajeById(id);
        return ResponseEntity.noContent().build();

    }

}
