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

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;

import cr.ac.una.springnova.domain.BaseEntity;
import cr.ac.una.springnova.domain.CampoConfigurable;
import cr.ac.una.springnova.domain.Usuario;
import cr.ac.una.springnova.utils.Constants;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Representa la entidad {@code FuncionarioAnualidadNom} que se mapea 
 * de la tabla {@code FUNCIONARIO_ANUALIDAD_NOM}.
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Entity
@Table(name = "FUNCIONARIO_ANUALIDAD_NOM")
@AttributeOverride(name = "id", column = @Column(name = "ID_FUNCIONARIO_ANUALIDAD_NOM"))
@SequenceGenerator(name = "sequence", sequenceName = "SQ_FUNCIONARIO_ANUALIDAD_NOM", allocationSize = 1)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
public class FuncionarioAnualidadNom extends BaseEntity<Usuario, CampoConfigurable> {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "FUNCIONARIO", 
            referencedColumnName="ID_FUNCIONARIO", 
            nullable = false, 
            insertable=false, 
            updatable=false)
    @JsonBackReference
    private Funcionario funcionario;

    @Column(name = "FECHA_DESDE")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN) 
    private LocalDate fechaDesde;

    @Column(name = "FECHA_HASTA")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaHasta;
    
    @Column(name = "MONTO")
    private BigDecimal monto;
    
    @Column(name = "OBSERVACIONES")
    private String observaciones;

    @Column(name = "CALIFICACION_POND_EVAL", columnDefinition = "NUMBER(10,2)")
    private BigDecimal calificacionPondEval;
}