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
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import cr.ac.una.springnova.domain.BaseEntity;
import cr.ac.una.springnova.domain.CampoConfigurable;
import cr.ac.una.springnova.domain.Usuario;
import cr.ac.una.springnova.utils.Constants;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa la entidad {@code Funcionario} que se mapea de la tabla 
 * {@code FUNCIONARIO}. Esta entidad es utilizada para almacenar 
 * información de los funcionarios.
 *
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@Entity
@Table(name = "FUNCIONARIO")
@AttributeOverride(name = "id", column = @Column(name = "ID_FUNCIONARIO"))
@SequenceGenerator(name = "sequence", sequenceName = "SQ_FUNCIONARIO", allocationSize = 1)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Funcionario extends BaseEntity<Usuario, CampoConfigurable> {
    
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "persona_fisica", referencedColumnName = "id_persona_fisica")
    private PersonaFisica personaFisica;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "TIPO_FUNCIONARIO")
    private TipoFuncionario tipoFuncionario;
    
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "FUNCIONARIO", nullable = false)
	@OrderBy("id")
    @JsonManagedReference
    private List<FuncionarioAnualidadNom> funcionarioAnualidadesNom;

    @Column(name = "FECHA_INGRESO_UNA")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaIngresoUNA;

    @Column(name = "FECHA_SALIDA_UNA")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaSalidaUNA;

    @Column(name = "FECHA_CUMPLIMIENTO_ANUALIDAD")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaCumplimientoAnualidad;

    @Column(name = "PORC_ANUALIDAD", columnDefinition = "NUMBER(5,2)")
    private BigDecimal porcAnualidad;

    @Column(name = "RECONOCIMIENTO_ANTERIOR")
    private boolean reconocimientoAnterior;

    // @NotEmpty
    // @Size(min = 5, max = 10)
    // @Lob
    @Column(name = "NOTAS")
    private String notas;

    @Column(name = "FECHA_CUMPLIMIENTO_VACACION")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaCumplimientoVacacion;

    @Column(name = "ANHO_VACACION_RECONOCIDO")
    private BigDecimal anhoVacacionReconocido;

    @Column(name = "FECHA_INICIO_ESCALAFON")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = Constants.LOCAL_DATE_PATTERN)
    private LocalDate fechaInicioEscalafon;

    @Transient
    private String nombrePersona;

    @Override
	public int hashCode() {
		return Objects.hash(personaFisica, this.getId());
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Funcionario other = (Funcionario) obj;
		return Objects.equals(personaFisica, other.personaFisica) && this.getId() == other.getId();
	}

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder();
		builder.append("Funcionario [id=").append(this.getId())
		       .append(", PersonaFisica=").append(personaFisica)
		       .append("]");
		return builder.toString(); 
    }

    public String getNombrePersona() {
        return personaFisica != null ? personaFisica.getPrimerNombre() : "";
    }
}