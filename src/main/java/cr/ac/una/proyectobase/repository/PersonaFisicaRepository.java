/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.repository;

import org.springframework.stereotype.Repository;

import cr.ac.una.proyectobase.domain.PersonaFisica;
import cr.ac.una.springnova.repository.BaseRepository;

/**
 * Spring Data Repository para la entidad {@link PersonaFisica}. 
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */ 
@Repository
public interface PersonaFisicaRepository extends BaseRepository<PersonaFisica> {
    
}