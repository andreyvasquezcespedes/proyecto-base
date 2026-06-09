package cr.ac.una.proyectobase.controller;

import java.util.Collection;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cr.ac.una.proyectobase.domain.Funcionario;
import cr.ac.una.proyectobase.service.FuncionarioService;
import cr.ac.una.springnova.controller.BaseController;
import cr.ac.una.springnova.model.Response;

/**
 * Controlador REST responsable de gestionar las operaciones relacionadas 
 * con la entidad {@link Funcionario}.
 * 
 * @author Andrey Vasquez Cespedes
 * @author Valeria Herrera Rodríguez
 * @version 1.0
 */
@RestController
@RequestMapping(path = "/api/funcionario")
class FuncionarioController extends BaseController <Funcionario, FuncionarioService> {

	@GetMapping(path = "/personaFisica/{persona}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Response<Funcionario>> findAllByPersonaFisica(@PathVariable(name = "persona") Long persona) throws Exception {

		Funcionario data = this.service.findByPersonaFisica(persona);
		Response<Funcionario> response = Response.<Funcionario>builder()
			.title("FindAllByPersonaFisica")
			.description(data == null ? "ResourceNotFound" : null)
			.descriptionParams(data == null ? List.of() : List.of(persona.toString()))
			.data(data)
			.build();

		return this.dataBuilder.setResponse(response);
	}

	@GetMapping(path = "/persona/{persona}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Response<Funcionario>> findAllByPersona(@PathVariable(name = "persona") Long persona) throws Exception {

		Funcionario data = this.service.findByPersona(persona);
		Response<Funcionario> response = Response.<Funcionario>builder()
			.title("FindAllByPersona")
			.description(data == null ? "ResourceNotFound" : null)
			.descriptionParams(data == null ? List.of() : List.of(persona.toString()))
			.data(data)
			.build();

		return this.dataBuilder.setResponse(response);
	}

	@GetMapping(path = "/primerNombre/{primerNombre}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Response<Collection<Funcionario>>> findAllByPrimerNombre(@PathVariable(name = "primerNombre") String primerNombre) throws Exception {
		
		Collection<Funcionario> data = this.service.findByPersonaPrimerNombre(primerNombre);
		Response<Collection<Funcionario>> response = Response.<Collection<Funcionario>>builder()
				.title("FindAllByPrimerNombre")
				.description(data == null ? "ResourceNotFound" : null)
				.descriptionParams(data == null ? List.of() : List.of(primerNombre))
				.data(data)
				.build();

		return this.dataBuilder.setResponse(response);
	}

	@GetMapping(path = "/personaOrPrimerNombre/{persona}/{primerNombre}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Response<Collection<Funcionario>>> findByPersonaOrPrimerNombre(@PathVariable(name = "persona") Long persona, @PathVariable(name = "primerNombre") String primerNombre) throws Exception {

		Collection<Funcionario> data = this.service.findByPersonaOrPersonaPrimerNombre(persona, primerNombre);
		Response<Collection<Funcionario>> response = Response.<Collection<Funcionario>>builder()
				.title("FindByPersonaOrPrimerNombre")
				.description(data == null ? "ResourceNotFound" : null)
				.descriptionParams(data == null ? List.of() : List.of(persona.toString()))
				.data(data)
				.build();

		return this.dataBuilder.setResponse(response);
	}
}