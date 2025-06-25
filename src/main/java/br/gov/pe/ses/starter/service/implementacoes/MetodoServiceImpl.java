package br.gov.pe.ses.starter.service.implementacoes;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import br.gov.pe.ses.starter.data.repository.MetodoRepository;
import br.gov.pe.ses.starter.data.specifications.MetodoEspecification;
import br.gov.pe.ses.starter.data.specifications.OrdenacaoUtil;
import br.gov.pe.ses.starter.data.specifications.PacienteEspecification;
import br.gov.pe.ses.starter.dto.MetodoFiltroDTO;
import br.gov.pe.ses.starter.entidades.publico.Metodo;
import br.gov.pe.ses.starter.entidades.publico.Paciente;
import br.gov.pe.ses.starter.exception.NegocioException;
import br.gov.pe.ses.starter.service.interfaces.MetodoService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetodoServiceImpl implements MetodoService {
	
	private final MetodoRepository metodoRepository;
	
	
	@Override
	public Page<Metodo> buscaPaginada(MetodoFiltroDTO filtro) {
		Sort ordenacao = Sort.by(Sort.Order.asc("metodo.nome"));

		Specification<Metodo> restricoes = MetodoEspecification.build(filtro);
		ordenacao = OrdenacaoUtil.criar(filtro.getSortBy());

		Pageable page = PageRequest.of(filtro.getQtdRegistros(), filtro.getPageSize(), ordenacao);

		return metodoRepository.findAll(restricoes, page);
	}

	@Override
	public Metodo porIdComDependencias(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Metodo cadastrar(Metodo metodo) throws NegocioException {
		return metodoRepository.save(metodo);
	}

	@Override
	public Metodo alterarStatus(Metodo metodo) throws NegocioException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Metodo> listarMetodosAtivos() {
		// TODO Auto-generated method stub
		return null;
	}

	

}
