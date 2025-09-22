package com.luismontes.projects.persistence.repository;

import com.luismontes.projects.persistence.entity.PeliculaSeries;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PeliculaSeriesCrudRepository extends JpaRepository<PeliculaSeries, Long>, JpaSpecificationExecutor<PeliculaSeries> {

}
