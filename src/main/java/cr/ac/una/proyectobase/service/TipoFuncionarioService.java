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

import cr.ac.una.proyectobase.domain.TipoFuncionario;
import cr.ac.una.springnova.service.EntityService;

/**
 * Interfaz para el mantenimiento de {@link TipoFuncionario}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public interface TipoFuncionarioService extends EntityService <TipoFuncionario>{

    /**
     * Cuenta la cantidad total de registros de la entidad {@link TipoFuncionario}.
     *
     * @return el número total de registros de tipo {@link TipoFuncionario}.
     */
    long count();

    /**
     * Genera un reporte de una entidad de {@link TipoFuncionario}.
     *
     * @param tipoFuncionarios el objeto {@link TipoFuncionario} para el cual se generará el reporte.
     */
    void reporte(TipoFuncionario tipoFuncionario);

    /**
     * Genera un reporte para una colección de objetos de la entidad {@link TipoFuncionario}.
     *
     * @param tipoFuncionarios una colección de objetos {@link TipoFuncionario} para los cuales se generará el reporte.
     */
    void reporte(Collection<TipoFuncionario> tipoFuncionarios);

    /**
     * Genera un reporte basado en un contador de registros de la entidad {@link TipoFuncionario}.
     *
     * @param count el número de registros para los cuales se generará el reporte.
     */
    void reporte(long count);
}