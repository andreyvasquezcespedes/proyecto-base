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

/**
 * Clase para especificacion de la entidad {@link Funcionario}.
 *  
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public class FuncionarioSpecs {
    
    public static Specification<Funcionario> personaEquals(final Long persona) {
        return (root, cq, cb) -> {
            Join<Funcionario, PersonaFisica> joinPersonaFisica = root.join(AttributeNameEnum.PERSONA_FISICA.getKey());
            Expression<String> wherePersona = joinPersonaFisica.get(AttributeNameEnum.PERSONA.getKey());
            return cb.equal(wherePersona, persona);
        };
    }

    public static Specification<Funcionario> primerNombrePersonaEquals(final String primerNombre) {
        return (root, cq, cb) -> {
            Join<Funcionario, PersonaFisica> joinPersonaFisica = root.join(AttributeNameEnum.PERSONA_FISICA.getKey());
            Expression<String> wherePrimerNombre = joinPersonaFisica.get(AttributeNameEnum.PRIMER_NOMBRE.getKey());
            Expression<String> litPrimerNombre = cb.literal(primerNombre.toUpperCase());
            return cb.equal(wherePrimerNombre, litPrimerNombre);
        };
    }
}