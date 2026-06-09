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

import cr.ac.una.proyectobase.domain.TipoFuncionario;
import cr.ac.una.proyectobase.service.TipoFuncionarioService;
import cr.ac.una.springnova.controller.BaseController;

/**
 * Controlador REST responsable de gestionar las operaciones 
 * relacionadas con la entidad {@link TipoFuncionario}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@RestController
@RequestMapping(path = "/api/tipoFuncionario")
class TipoFuncionarioController extends BaseController <TipoFuncionario, TipoFuncionarioService>{

}