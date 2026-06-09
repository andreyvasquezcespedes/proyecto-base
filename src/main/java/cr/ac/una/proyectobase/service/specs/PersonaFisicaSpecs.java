/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.service.specs;

import org.springframework.data.jpa.domain.Specification;

import cr.ac.una.proyectobase.domain.Funcionario;
import cr.ac.una.proyectobase.domain.PersonaFisica;
import cr.ac.una.proyectobase.enums.AttributeNameEnum;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

/**
 * Clase para especificacion de la entidad {@link PersonaFisica}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public class PersonaFisicaSpecs {
    
    public static Specification<PersonaFisica> personaFisicaIsNotFuncionario() {
        return (root, cq, cb) -> {
            Join<PersonaFisica, Funcionario> joinFuncionario = root.join(AttributeNameEnum.FUNCIONARIO.getKey(), JoinType.LEFT);
            Expression<String> wherePersonaFisica = joinFuncionario.get(AttributeNameEnum.PERSONA_FISICA.getKey());
            return cb.isNull(wherePersonaFisica);
        };
    }
}