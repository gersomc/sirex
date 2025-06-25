package br.gov.pe.ses.starter.data.specifications;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

import br.gov.pe.ses.starter.dto.MetodoFiltroDTO;
import br.gov.pe.ses.starter.entidades.publico.Metodo;
import jakarta.persistence.criteria.Predicate;

public class MetodoEspecification {

	public static Specification<Metodo> build(MetodoFiltroDTO filtro) {

		return (root, query, criteriaBuilder) -> {

			List<Predicate> criterios = new ArrayList<>();

			if (ObjectUtils.allNotNull(filtro)) {

				if (StringUtils.isNotEmpty(filtro.getNome())) {
					String parametro = "%" + (filtro.getNome()).toLowerCase() + "%";

					Predicate likeLower = criteriaBuilder.like(criteriaBuilder.lower(root.get("nome").get("nome")),
							parametro);

					criterios.add(likeLower);
				}

			}

			return criteriaBuilder.and(criterios.toArray(new Predicate[0]));
		};
	}

}
