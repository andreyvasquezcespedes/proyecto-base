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

import cr.ac.una.proyectobase.domain.ProyectoBase;
import cr.ac.una.springnova.repository.BaseRepository;

/**
 * Spring Data Repository para la entidad {@link ProyectoBase}. 
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@Repository
public interface ProyectoBaseRepository extends BaseRepository<ProyectoBase> {

}
