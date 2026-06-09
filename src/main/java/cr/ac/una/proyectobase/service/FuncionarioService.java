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

import java.util.Collection;
import java.util.List;

import cr.ac.una.proyectobase.domain.Funcionario;
import cr.ac.una.springnova.service.EntityService;

/**
 * Interfaz para el mantenimiento de {@link Funcionario}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public interface FuncionarioService extends EntityService <Funcionario> {

  /**
   * Cuenta la cantidad total de registros de la entidad {@link Funcionario}.
   *
   * @return el número total de registros de {@link Funcionario}.
   */
  long count();

  /**
   * Genera un reporte de una entidad {@link Funcionario}.
   *
   * @param funcionario el objeto de tipo {@link Funcionario} para el cual se generará el reporte.
   */
  void reporte(Funcionario funcionario);

  /**
   * Genera un reporte para una colección de objetos de la entidad {@link Funcionario}.
   *
   * @param funcionario una colección de objetos de tipo {@link Funcionario} para los cuales se generará el reporte.
   */
  void reporte(Collection<Funcionario> funcionario);

  /**
   * Genera un reporte basado en un contador de registros de la entidad {@link Funcionario}.
   *
   * @param count el número de registros para los cuales se generará el reporte.
   */
  void reporte(long count);

  /**
   * Obtiene un registro de la entidad {@link Funcionario}.
   *
   * @param persona identificación de un usuario.
   * @return objeto de la entidad {@link Funcionario}.
   * @throws Exception si ocurre un error durante la consulta.
   */
  Funcionario findByPersonaFisica(Long persona) throws Exception;
    
  /**
   * Obtiene un registro de la entidad {@link Funcionario}.
   *
   * @param persona identificación de un usuario.
   * @return objeto de la entidad {@link Funcionario}.
   * @throws Exception si ocurre un error durante la consulta.
   */
  Funcionario findByPersona(Long persona) throws Exception;
    

  /**
   * Obtiene todos los registros de la entidad {@link Funcionario} según una
   * identificación o un nombre de usuario.
   *
   * @param persona identificación de un usuario.
   * @param primerNombre nombre del usuario.
   * @return una lista con objetos de la entidad {@link Funcionario}.
   * @throws Exception si ocurre un error durante la consulta.
   */
  List<Funcionario> findByPersonaOrPersonaPrimerNombre(Long persona, String primerNombre) throws Exception;
    
  /**
   * Obtiene todos los registros de la entidad {@link Funcionario}
   * asociados al nombre de un usuario.
   *
   * @param primerNombre nombre del usuario.
   * @return objeto de la entidad {@link Funcionario}.
   * @throws Exception si ocurre un error durante la consulta.
   */
  List<Funcionario> findByPersonaPrimerNombre(String primerNombre) throws Exception; 
}