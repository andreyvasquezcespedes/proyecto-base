/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeración que define nombres de atributos utilizados en el 
 * microservicio {@code funcionario}. Cada atributo tiene un valor 
 * asociado, representado por una cadena de texto ({@code String}). 
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Getter
@AllArgsConstructor
public enum AttributeNameEnum {

    FUNCIONARIO("funcionario"),
    PERSONA("persona"),
    PERSONA_FISICA("personaFisica"),
    PRIMER_NOMBRE("primerNombre");

    private final String key;   
}