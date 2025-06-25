package br.gov.pe.ses.starter.data.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.gov.pe.ses.starter.entidades.publico.Metodo;

@Repository
public interface MetodoRepository extends JpaRepository<Metodo, Long> {

	List<Metodo> findAll(Specification<Metodo> spec);

	Page<Metodo> findAll(Specification<Metodo> spec, Pageable page);
	
	

}
