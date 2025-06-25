package br.gov.pe.ses.starter.service.interfaces;

import java.util.List;

import org.springframework.data.domain.Page;

import br.gov.pe.ses.starter.dto.MetodoFiltroDTO;
import br.gov.pe.ses.starter.entidades.publico.Metodo;
import br.gov.pe.ses.starter.exception.NegocioException;

public interface MetodoService {

	public Page<Metodo> buscaPaginada(MetodoFiltroDTO filtro);

	public Metodo porIdComDependencias(Long id);

	public Metodo cadastrar(Metodo metodo) throws NegocioException;
	
	public Metodo alterarStatus(Metodo metodo) throws NegocioException;

	public List<Metodo> listarMetodosAtivos();

	
}
