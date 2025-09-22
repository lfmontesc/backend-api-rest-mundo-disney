package com.luismontes.projects.persistence.specification;

import com.luismontes.projects.dto.request.PersonajeSearchCriteria;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import com.luismontes.projects.persistence.entity.Personaje;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

/**
 *
 * @author lfmontesc
 */
public class FindAllPersonajesSpecification implements Specification<Personaje> {

    //DTO con los criterios de busqueda
    private PersonajeSearchCriteria searchCriteria;

    public FindAllPersonajesSpecification(PersonajeSearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
    }

    @Override
    public Predicate toPredicate(Root<Personaje> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
        //root = representa la entidad principal sobre la cual se esta haciendo la consulta
        //root = Ejemplo: from Personajes
        //query = proporciona acceso a los criterios de consulta en si mismo o en los bloques que se pueda armar una query como tal
        //criteriaBuilder = se utiliza como una fabrica que nos permite construir predicados y expresiones para la consulta que devuelven false o true

        List<Predicate> predicates = new ArrayList<>();

        //sino es nulo y no es cadena vacia ingreso al if
        if (StringUtils.hasText(searchCriteria.nombre())) {
            Predicate nombreLike = criteriaBuilder.like(root.get("nombre"), "%" + searchCriteria.nombre().toLowerCase() + "%");
            //m.nombre like '%hffghhf%'

            //lo agrego a la lista de predicados
            predicates.add(nombreLike);

        }

        // si la edad es distinta de null y está dentro del rango válido (0–125) entra al if
        if (searchCriteria.edad() != null && searchCriteria.edad() >= 0 && searchCriteria.edad() <= 125) {
            Predicate edadEqual = criteriaBuilder.equal(root.get("edad"), searchCriteria.edad());
            // m.edad = ?
            predicates.add(edadEqual);
        }

        // si el peso es distinto de null y es >=0 entra al if
        if (searchCriteria.peso() != null && searchCriteria.peso() >= 0) {
            Predicate pesoEqual = criteriaBuilder.equal(root.get("peso"), searchCriteria.peso());
            // m.peso = ?
            predicates.add(pesoEqual);
        }

        //Buscame todos los personajes que estan relacionado con una pelicula por Id
        //sino es nulo y no es cadena vacia ingreso al if se crea el join y se agrega al predicado
        if (searchCriteria.peliculaSeriesId() != null) {
            /*select p.* from personajes p join personaje_pelicula_series pps on p.id =pps.personaje_id
                             join pelicula_series ps on ps.id = pps.pelicula_series_id  where ps.id = 1*/
            Join<Personaje, PeliculaSeries> joinPersonajePeliculaSeries = root.join("peliculaSeries", JoinType.INNER);
            //Join<PeliculaSeries, Personaje> joinPeliculaSeriesPersonaje = joinPersonajePeliculaSeries.join("personajes");

            Predicate peliculaSeriesIdEqual = criteriaBuilder.equal(joinPersonajePeliculaSeries.get("id"), searchCriteria.peliculaSeriesId());

            predicates.add(peliculaSeriesIdEqual);
        }

        //CREAMOS EL ARREGLO DE PREDICADOS
        Predicate[] predicatesAsArray = new Predicate[0];

        //insertamos los valores al arreglo predicatesAsArray
        return criteriaBuilder.and(predicates.toArray(predicatesAsArray));

    }

}
