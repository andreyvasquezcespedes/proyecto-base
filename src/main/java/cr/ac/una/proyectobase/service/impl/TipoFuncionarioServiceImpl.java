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

import java.util.Collection;
import java.util.Objects;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cr.ac.una.proyectobase.domain.TipoFuncionario;
import cr.ac.una.proyectobase.repository.TipoFuncionarioRepository;
import cr.ac.una.proyectobase.service.TipoFuncionarioService;
import cr.ac.una.springnova.service.impl.EntityServiceImpl;
import lombok.AllArgsConstructor;


/**
 * Implementación del Servicio {@link TipoFuncionarioService} 
 * para gestionar la entidad {@link TipoFuncionario}
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Service
@Transactional
@AllArgsConstructor
public class TipoFuncionarioServiceImpl extends EntityServiceImpl<TipoFuncionario, TipoFuncionarioRepository> implements TipoFuncionarioService {

    private final TipoFuncionarioRepository tipoFuncionarioRepository;
 
    /**
     * Cuenta la cantidad total de registros de la entidad {@link TipoFuncionario}.
     *
     * @return el número total de registros de tipo {@link TipoFuncionario}.
     */
    @Override
    public long count() {
        return this.repository.count();
    }

    /**
     * Guarda un objeto de la entidad {@link TipoFuncionario} en la BD.
     * 
     * @param tipoFuncionario un objeto de la entidad {@link TipoFuncionario}.
     * @return un objeto de la entidad {@link TipoFuncionario}.
     * @throws Exception si ocurre un error durante la operación.
     */
    @Override
    public TipoFuncionario save(TipoFuncionario tipoFuncionario) throws Exception {
        
        if (Objects.nonNull(tipoFuncionario.getId()) && tipoFuncionarioRepository.existsById(tipoFuncionario.getId())
                || tipoFuncionarioRepository.existsByDescripcion(tipoFuncionario.getDescripcion())) {
            throw new IllegalArgumentException();
        }

        return tipoFuncionarioRepository.save(tipoFuncionario);
    }

    /**
     * Obtiene un registro de la entidad {@link TipoFuncionario} 
     * según una identificación proporcionada.
     * 
     * @param id la identificación del {@link TipoFuncionario} que se desea obtener.
     * @return un objeto de la entidad {@link TipoFuncionario}.
     * @throws Exception si ocurre un error durante la operación.
     */
    @Override
    public TipoFuncionario findOne(Long id) throws Exception {
        TipoFuncionario tipoFuncionario = null;
        tipoFuncionario = tipoFuncionarioRepository.findById(id)
                .orElseThrow(() -> new EmptyResultDataAccessException(1));
        return tipoFuncionario;
    }

    /**
     * Genera un reporte de una entidad de {@link TipoFuncionario}.
     *
     * @param tipoFuncionarios el objeto {@link TipoFuncionario} para el cual se generará el reporte.
     */
    @Override
    public void reporte(TipoFuncionario tipoFuncionario) {
        System.out.println("Reporte TipoFuncionario");
        System.out.println(tipoFuncionario.toString());
    }

    /**
     * Genera un reporte para una colección de objetos de la entidad {@link TipoFuncionario}.
     *
     * @param tipoFuncionarios una colección de objetos {@link TipoFuncionario} para los cuales se generará el reporte.
     */
    @Override
    public void reporte(Collection<TipoFuncionario> tipoFuncionarios) {
        System.out.println("Reporte TipoFuncionarios...");
        
        for (TipoFuncionario tipoFuncionario : tipoFuncionarios) {
            reporte(tipoFuncionario);
        }
    }

    /**
     * Genera un reporte basado en un contador de registros 
     * de la entidad {@link TipoFuncionario}.
     *
     * @param count el número de registros para los cuales se generará el reporte.
     */
    @Override
    public void reporte(long count) {
        System.out.println("Reporte Cantidad TipoFuncionarios: " + count);
    }
}