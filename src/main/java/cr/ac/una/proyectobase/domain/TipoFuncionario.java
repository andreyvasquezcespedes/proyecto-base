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
 * Representa la entidad {@code TipoFuncionario} que se mapea de 
 * la tabla {@code TIPO_FUNCIONARIO}. 
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Entity
@Table(name = "TIPO_FUNCIONARIO")
@AttributeOverride(name = "id", column = @Column(name = "ID_TIPO_FUNCIONARIO"))
@SequenceGenerator(name = "sequence", sequenceName = "SQ_TIPO_FUNCIONARIO", allocationSize = 1)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
public class TipoFuncionario extends BaseEntity<Usuario, CampoConfigurable> {
    
    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "ACTIVO")
    private Boolean activo;
}