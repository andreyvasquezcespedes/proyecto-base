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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cr.ac.una.proyectobase.domain.Funcionario;
import cr.ac.una.proyectobase.repository.FuncionarioRepository;
import cr.ac.una.proyectobase.service.FuncionarioService;
import cr.ac.una.proyectobase.service.specs.FuncionarioSpecs;
import cr.ac.una.proyectobase.util.ConstantesFuncionario;
import cr.ac.una.springnova.service.impl.EntityServiceImpl;
import cr.ac.una.springnova.utils.SpecificationUtil;
import lombok.AllArgsConstructor;

/**
 * Implementación del Servicio {@link FuncionarioService} 
 * para gestionar la entidad {@link Funcionario}
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Service
@Transactional
@AllArgsConstructor
public class FuncionarioServiceImpl extends EntityServiceImpl<Funcionario, FuncionarioRepository> implements FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;

    /**
     * Ver {@link EntityService#findAll(java.util.ArrayList, org.springframework.data.domain.Pageable)()}
     *
     * @param filterSpecifications
     * @param pageable
     * @return
     */
    @Override
    public Page<Funcionario> findAll(int page, int size, List<String> sortBy, List<String> filterBy) throws Throwable {
        filterBy = filterBy != null ? SpecificationUtil.cambiarValores(filterBy, ConstantesFuncionario.COLUMNAS) : new ArrayList<>();

        return super.findAll(page, size, sortBy, filterBy);
    }

    /**
	 * Obtiene un registro de la entidad {@link Funcionario}.
	 *
	 * @param persona identificación de un usuario.
	 * @return objeto de la entidad {@link Funcionario}.
	 * @throws Exception si ocurre un error durante la consulta.
	 */
    @Override
    public Funcionario findByPersonaFisica(Long persona) throws Exception {
        Optional<Funcionario> funcionario = funcionarioRepository.findByPersonaFisica(persona);

        if (funcionario.isPresent()) {
            return funcionario.get();
        } 

        return null;
    }

    /**
     * Genera un reporte de una entidad {@link Funcionario}.
     *
     * @param funcionario el objeto de tipo {@link Funcionario} para el cual se generará el reporte.
     */
    @Override
    public void reporte(Funcionario funcionario) {
        System.out.println("Reporte Funcionario");
        System.out.println(funcionario.toString());
    }

    /**
     * Genera un reporte para una colección de objetos de la entidad {@link Funcionario}.
     *
     * @param funcionario una colección de objetos de tipo {@link Funcionario} para los cuales se generará el reporte.
     */
    @Override
    public void reporte(Collection<Funcionario> funcionarios) {
        System.out.println("Reporte Funcionarios...");
        for (Funcionario funcionario : funcionarios) {
            reporte(funcionario);
        }
    }

    /**
     * Genera un reporte basado en un contador de registros de la entidad {@link Funcionario}.
     *
     * @param count el número de registros para los cuales se generará el reporte.
     */
    @Override
    public void reporte(long count) {
        System.out.println("Reporte Cantidad Funcionarios: " + count);
    }

    /**
     * Cuenta la cantidad total de registros de la entidad {@link Funcionario}.
     *
     * @return el número total de registros de {@link Funcionario}.
     */
    @Override
    public long count() {
        return funcionarioRepository.count();
    }

    /**
	 * Obtiene un registro de la entidad {@link Funcionario}.
	 *
	 * @param persona identificación de un usuario.
	 * @return objeto de la entidad {@link Funcionario}.
	 * @throws Exception si ocurre un error durante la consulta.
	 */
    @Override
    public Funcionario findByPersona(Long persona) throws Exception {
        Specification<Funcionario> specPersona = FuncionarioSpecs.personaEquals(persona);
        Optional<Funcionario> funcionario = this.repository.findOne(Specification.where(specPersona));
        
        if (funcionario.isPresent()) {
            return funcionario.get();

        } 
        
        return null;
    }

    /**
	 * Obtiene todos los registros de la entidad {@link Funcionario}
	 * asociados al nombre de un usuario.
	 *
	 * @param primerNombre nombre del usuario.
	 * @return objeto de la entidad {@link Funcionario}.
	 * @throws Exception si ocurre un error durante la consulta.
	 */
    @Override
    public List<Funcionario> findByPersonaPrimerNombre(String primerNombre) throws Exception {
        Specification<Funcionario> specPrimerNombre = FuncionarioSpecs.primerNombrePersonaEquals(primerNombre);
        List<Funcionario> funcionarios = this.repository.findAll(specPrimerNombre);
        
        if (Objects.isNull(funcionarios) || funcionarios.isEmpty()) {
            return null;
        }
        
        return funcionarios;
    }

    /**
	 * Obtiene todos los registros de la entidad {@link Funcionario} según una
	 * identificación o un nombre de usuario.
	 *
	 * @param persona identificación de un usuario.
	 * @param primerNombre nombre del usuario.
	 * @return una lista con objetos de la entidad {@link Funcionario}.
	 * @throws Exception si ocurre un error durante la consulta.
	 */
    @Override
    public List<Funcionario> findByPersonaOrPersonaPrimerNombre(Long persona, String primerNombre) throws Exception {
        Specification<Funcionario> specFinal;
        Specification<Funcionario> specPersona = FuncionarioSpecs.personaEquals(persona);
        Specification<Funcionario> specPrimerNombre = FuncionarioSpecs.primerNombrePersonaEquals(primerNombre);
        specFinal = Specification.where(specPersona).or(specPrimerNombre);

        List<Funcionario> funcionarios = this.repository.findAll(specFinal);
        
        if (Objects.isNull(funcionarios) || funcionarios.isEmpty()) {
            return null;
        }
        
        return funcionarios;
    } 
}