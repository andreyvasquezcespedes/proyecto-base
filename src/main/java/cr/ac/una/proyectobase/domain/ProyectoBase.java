/*
 * Copyright (c) 2024.
 *
 * Centro de Gestion Informatica
 * Direccion de Tecnologias de la Informacion y Comunicacion
 * Universidad Nacional - Costa Rica
 * http://www.una.ac.cr
 *
 */
package cr.ac.una.proyectobase.domain;

import cr.ac.una.springnova.domain.BaseEntity;
import cr.ac.una.springnova.domain.CampoConfigurable;
import cr.ac.una.springnova.domain.Usuario;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Representa la entidad {@code ProyectoBase} que se mapea de la tabla {@code PROYECTO_BASE}. 
 * [Breve descripción de la entidad].
 * 
 * @author [autor responsable de crear el archivo]
 * @version [versión del proyecto]
 */
@Entity
@Table(name = "PROYECTO_BASE")
@AttributeOverride(name = "id", column = @Column(name = "ID_PROYECTO_BASE"))
@SequenceGenerator(name = "sequence", sequenceName = "SQ_PROYECTO_BASE", allocationSize = 1)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper=true)
public class ProyectoBase extends BaseEntity<Usuario, CampoConfigurable> {

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "ACTIVO")
    private Long activo;
}