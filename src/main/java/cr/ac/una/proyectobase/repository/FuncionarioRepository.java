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

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cr.ac.una.proyectobase.domain.Funcionario;
import cr.ac.una.springnova.repository.BaseRepository;

/**
 * Spring Data Repository para la entidad {@link Funcionario}. 
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */ 
@Repository
public interface FuncionarioRepository extends BaseRepository<Funcionario> {
    
    @Query("select ps.funcionario from PersonaFisica ps where ps.persona = :persona ")
    public Optional<Funcionario> findByPersonaFisica(@Param("persona") Long persona);
}