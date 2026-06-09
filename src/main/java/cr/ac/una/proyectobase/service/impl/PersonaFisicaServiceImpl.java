/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.service.impl;

import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import cr.ac.una.proyectobase.domain.PersonaFisica;
import cr.ac.una.proyectobase.repository.PersonaFisicaRepository;
import cr.ac.una.proyectobase.service.PersonaFisicaService;
import cr.ac.una.proyectobase.service.specs.PersonaFisicaSpecs;
import cr.ac.una.springnova.service.impl.EntityServiceImpl;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

/**
 * Implementación del Servicio {@link PersonaFisicaService} 
 * para gestionar la entidad {@link PersonaFisica}
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Service
@Transactional
@AllArgsConstructor
public class PersonaFisicaServiceImpl extends EntityServiceImpl<PersonaFisica, PersonaFisicaRepository> implements PersonaFisicaService {
    
    /**
     * Obtiene una página de registros de la entidad {@link PersonaFisica} 
     * que no están asociadas a la entidad {@link Funcionario}.
     *
     * @param pageable objeto de tipo {@code org.springframework.data.domain.Pageable}
     * @return una página de objetos {@link PersonaFisica}.
     */
    @Override
    public Page<PersonaFisica> findAllIsNotFuncionario(Pageable pageable) {
        Specification<PersonaFisica> specIsNotFuncionario = PersonaFisicaSpecs.personaFisicaIsNotFuncionario();
        Page<PersonaFisica> personaFisicas = repository.findAll(specIsNotFuncionario, pageable);
        
        if (Objects.isNull(personaFisicas) || personaFisicas.isEmpty()) {
            return null;
        }
        
        return personaFisicas;
    }
}