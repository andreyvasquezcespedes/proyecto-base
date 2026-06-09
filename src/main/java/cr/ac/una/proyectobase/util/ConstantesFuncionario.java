/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.util;

import java.util.Map;

/**
 * Clase para centralizar las constantes que se utilizan en el microservicio {@code funcionario}
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
public final class ConstantesFuncionario {

    private ConstantesFuncionario() {
        
    }
    
    public static final Map<String, String> COLUMNAS = Map.of(
        "personaPrimerNombre", "personaFisica.primerNombre",
        "personaSegundoNombre", "personaFisica.segundoNombre",
        "personaPrimerApellido", "personaFisica.primerApellido",
        "personaSegundoApellido", "personaFisica.segundoApellido",
        "persona", "personaFisica.persona"
    );
}