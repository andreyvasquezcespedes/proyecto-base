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

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import cr.ac.una.springnova.domain.BaseEntity;
import cr.ac.una.springnova.domain.CampoConfigurable;
import cr.ac.una.springnova.domain.Usuario;
import cr.ac.una.springnova.utils.Constants;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Representa la entidad {@code PersonaFisica} que se mapea 
 * de la tabla {@code PERSONA_FISICA}. 
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Entity
@Table(name = "PERSONA_FISICA")
@AttributeOverride(name = "id", column= @Column(name = "ID_PERSONA_FISICA"))
@SequenceGenerator(name = "sequence", sequenceName = "SQ_PERSONA_FISICA", allocationSize = 1)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
public class PersonaFisica extends BaseEntity<Usuario, CampoConfigurable> {
    
    @OneToOne(mappedBy = "personaFisica")
    @JsonIgnore
    private Funcionario funcionario;

    @Column(name = "PERSONA")
    private Long persona;

    @Column(name = "GENERO", nullable = false)
    private Long genero;

    @Column(name = "PRIMER_NOMBRE")
    private String primerNombre;
    
    @Column(name = "SEGUNDO_NOMBRE")
    private String segundoNombre;
    
    @Column(name = "PRIMER_APELLIDO")
    private String primerApellido;
    
    @Column(name = "SEGUNDO_APELLIDO")
    private String segundoApellido;
    
    @Column(name = "CONOCIDO_COMO")
    private String conocidoComo;
    
    @Column(name = "FOTOGRAFIA")
    @Lob
    private byte[] fotografia;
    
    @Column(name = "FECHA_NACIMIENTO")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaNacimiento;
    
    @Column(name = "FECHA_VENCIMIENTO_VISA")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaVencimientoVisa;
    
    @Column(name = "FECHA_ESTADO_CIVIL")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaEstadoCivil;
    
    @Column(name = "HIJOS")
    private Integer hijos;
    
    @Column(name = "ASEGURADO")
    private boolean asegurado;
    
    @Column(name = "NUMERO_ASEGURADO")
    private String numeroAsegurado;

    @Column(name = "DONADOR_SANGRE")
    private boolean donadorSangre;
    
    @Column(name = "PERMISO_PORTACION_ARMAS")
    private boolean permisoPortacionArmas;
    
    @Column(name = "FECHA_EXPIRACION_PORTACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaExpiracionPortacion;
    
    @Column(name = "PERCIBE_JUBILACION")
    private boolean percibeJubilacion;
    
    @Column(name = "FECHA_JUBILACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaJubilacion;
    
    @Column(name = "FALLECIDO")
    private boolean fallecido;
    
    @Column(name = "FECHA_FALLECIMIENTO")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaFallecimiento;
    
    @Column(name = "PRESTACION_SECTOR_PUBLICO")
    private boolean prestacionSectorPublico;
    
    @Column(name = "FECHA_PAGO_PRESTACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaPagoPrestacion;
    
    @Column(name = "INFORMACION_SUMINISTRADA")
    private boolean informacionSuministrada;
    
    @Column(name = "ASUMO_RESPONSABILIDAD")
    private boolean asumoResponsabilidad;
    
    @Lob
    @Column(name = "NOTAS")
    private String notas;
    
    @Column(name = "APELLIDO1_CCSS")
    private String apellido1CCSS;
    
    @Column(name = "APELLIDO2_CCSS")
    private String apellido2CCSS;
    
    @Column(name = "NOMBRE_CCSS")
    private String nombreCCSS;
    
    @Column(name = "EXTRANJERO_CCSS")
    private Boolean extranjeroCCSS;    
    
    @Column(name = "CERTIFICADO_IDONEIDAD_MENTAL")
    private boolean certificadoIdoneidadMental;
    
    @Column(name = "FECHA_EXPIRACION_IDONEIDAD")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaExpiracionIdoneidad;    
    
    @Column(name = "EXAMEN_TEORICO_PRACTICO")
    private boolean examenTeoricoPractico;
    
    @Column(name = "FECHA_EMISION_EXAMEN_TEORICO") 
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaEmisionExamenTeorico;    
    
    @Column(name = "REGISTRO_HUELLAS_DACTILARES")
    private boolean registroHuellasDactilares;
    
    @Column(name = "FECHA_EMISION_HUELLAS")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaEmisionHuellas;
}
