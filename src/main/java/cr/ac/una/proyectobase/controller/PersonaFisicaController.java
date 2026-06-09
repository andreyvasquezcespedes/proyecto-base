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

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cr.ac.una.proyectobase.domain.PersonaFisica;
import cr.ac.una.proyectobase.service.PersonaFisicaService;
import cr.ac.una.springnova.controller.BaseController;
import cr.ac.una.springnova.model.Response;

/**
 * Controlador REST responsable de gestionar las operaciones 
 * relacionadas con la entidad {@link PersonaFisica}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@RestController
@RequestMapping(path = "/api/personaFisica")
public class PersonaFisicaController extends BaseController<PersonaFisica, PersonaFisicaService> {

    /**
	 * Maneja la solicitud HTTP GET para obtener un registro de la entidad {@link PersonaFisica}.
	 *
	 * @param page el número de página a obtener. El valor predeterminado es 1.
     * @param itemsPerPage la cantidad de registros por página. El valor predeterminado es 10.
     * @return {@link ResponseEntity} de tipo {@link Response} con el estado de la operación.
     * @throws Exception si ocurre un error durante la ejecución de la operación.
     */
    @GetMapping(path = "/isNotFuncionario/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<Page<PersonaFisica>>> findAllIsNotFuncionario(
            @RequestParam(name = "page", required = false, defaultValue = "1") int page,
            @RequestParam(name = "itemsPerPage", required = false, defaultValue = "10") int itemsPerPage) throws Exception {

        Pageable pageable = PageRequest.of(page - 1, itemsPerPage);
        Page<PersonaFisica> data = service.findAllIsNotFuncionario(pageable);
        
        Response<Page<PersonaFisica>> response = Response.<Page<PersonaFisica>>builder()
                .title("FindAllIsNotFuncionario")
                .description(data == null || data.isEmpty() ? "ResourceNotFound" : null)
                .data(data)
                .build();

        return this.dataBuilder.setResponse(response);
    }
}