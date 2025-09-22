package com.luismontes.projects.persistence.repository;

import com.luismontes.projects.persistence.entity.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonajeCrudRepository extends JpaRepository<Personaje, Long>, JpaSpecificationExecutor<Personaje> {

}
