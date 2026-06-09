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

import org.springframework.stereotype.Service;

import cr.ac.una.proyectobase.domain.ProyectoBase;
import cr.ac.una.proyectobase.repository.ProyectoBaseRepository;
import cr.ac.una.proyectobase.service.ProyectoBaseService;
import cr.ac.una.springnova.service.impl.EntityServiceImpl;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

/**
 * Implementación del Servicio {@link ProyectoBaseService} 
 * para gestionar la entidad {@link ProyectoBase}.
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@Service
@Transactional
@AllArgsConstructor
public class ProyectoBaseServiceImpl extends EntityServiceImpl<ProyectoBase, ProyectoBaseRepository> implements ProyectoBaseService {

}
