/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Clase principal de la aplicación encargada de arrancar la aplicación 
 * Spring Boot y habilitar la auditoría JPA para el microservicio {@code proyecto-base}.
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@SpringBootApplication
@EnableJpaAuditing
@ComponentScan(basePackages = { "cr.ac.una.proyectobase", "cr.ac.una.springnova" })
@EnableDiscoveryClient
public class ProyectoBaseApplication {

	/**
      * Método principal que arranca la aplicación Spring Boot.
      *
      * @param args los argumentos de la línea de comandos
      */
	public static void main(String[] args) {
		SpringApplication.run(ProyectoBaseApplication.class, args);
	}

}
