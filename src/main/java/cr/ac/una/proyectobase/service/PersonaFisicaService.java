/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import cr.ac.una.proyectobase.domain.PersonaFisica;
import cr.ac.una.springnova.service.EntityService;

/**
 * Interfaz para el mantenimiento de {@link PersonaFisica}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public interface PersonaFisicaService extends EntityService <PersonaFisica> {
    
    /**
     * Obtiene una página de registros de la entidad {@link PersonaFisica} 
     * que no están asociadas a la entidad {@link Funcionario}.
     *
     * @param pageable objeto de tipo {@code org.springframework.data.domain.Pageable}
     * @return una página de objetos {@link PersonaFisica}.
     */
    Page<PersonaFisica> findAllIsNotFuncionario(Pageable pageable);
}