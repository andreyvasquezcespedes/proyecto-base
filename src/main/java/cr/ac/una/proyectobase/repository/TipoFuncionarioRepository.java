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

import cr.ac.una.proyectobase.domain.TipoFuncionario;
import cr.ac.una.springnova.repository.BaseRepository;

/**
 * Spring Data Repository para la entidad {@link TipoFuncionario}. 
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public interface TipoFuncionarioRepository extends BaseRepository<TipoFuncionario> {

    boolean existsByDescripcion(String descripcion);
}