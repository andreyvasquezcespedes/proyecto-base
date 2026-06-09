/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cr.ac.una.proyectobase.domain.ProyectoBase;
import cr.ac.una.proyectobase.service.ProyectoBaseService;
import cr.ac.una.springnova.controller.BaseController;

/**
 * Controlador REST responsable de gestionar las operaciones
 * relacionadas con la entidad {@link ProyectoBase}.
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@RestController
@RequestMapping(path = "/api/proyectobase")
public class ProyectoBaseController extends BaseController <ProyectoBase, ProyectoBaseService> {
  
}
