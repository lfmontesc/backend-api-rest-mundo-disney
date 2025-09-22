package com.luismontes.projects.persistence.specification;

import com.luismontes.projects.dto.request.PeliculaSeriesSearchCriteria;
import com.luismontes.projects.persistence.entity.PeliculaSeries;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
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
public class FindAllPeliculaSeriesSpecification implements Specification<PeliculaSeries> {
    
    //DTO con los criterios de busqueda
    private PeliculaSeriesSearchCriteria searchCriteria;
    

    public FindAllPeliculaSeriesSpecification(PeliculaSeriesSearchCriteria searchCriteria) {
        this.searchCriteria = searchCriteria;
    }

    @Override
    public Predicate toPredicate(Root<PeliculaSeries> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

        List<Predicate> predicates = new ArrayList<>();

        if (StringUtils.hasText(searchCriteria.titulo())) {
            Predicate tituloLike = criteriaBuilder.like(root.get("titulo"), "%" + searchCriteria.titulo().toLowerCase() + "%");
            predicates.add(tituloLike);
        }

         // Filtro por generoId
        if (searchCriteria.generoId() != null) {
            Predicate generoIdEqual = criteriaBuilder.equal(root.get("genero").get("id"), searchCriteria.generoId());
            predicates.add(generoIdEqual);
        }
        
        // Ordenar por fechaCreacion
        if ("desc".equalsIgnoreCase(searchCriteria.orden())) {
            query.orderBy(criteriaBuilder.desc(root.get("fechaCreacion")));
        } else {
            query.orderBy(criteriaBuilder.asc(root.get("fechaCreacion")));
        }
       
        //CREAMOS EL ARREGLO DE PREDICADOS
        Predicate[] predicatesAsArray = new Predicate[0];

        //insertamos los valores al arreglo predicatesAsArray
        return criteriaBuilder.and(predicates.toArray(predicatesAsArray));
       

        
    }

}
