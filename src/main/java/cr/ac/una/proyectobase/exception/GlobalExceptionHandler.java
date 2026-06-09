/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

import cr.ac.una.proyectobase.domain.ProyectoBase;
import cr.ac.una.springnova.exception.BaseExceptionHandler;

/**
 * Controlador para el manejo de excepciones personalizadas en la entidad {@link ProyectoBase}. 
 * Extiende de {@code BaseExceptionHandler}.
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@ControllerAdvice
public class GlobalExceptionHandler extends BaseExceptionHandler {
}
