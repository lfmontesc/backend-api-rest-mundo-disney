package com.luismontes.projects.persistence.repository;

import com.luismontes.projects.persistence.entity.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneroCrudRepository extends JpaRepository<Genero, Long> {

}
