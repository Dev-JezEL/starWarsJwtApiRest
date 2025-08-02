package com.pruebasTiendas3b.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pruebasTiendas3b.dto.PersonajeDTO;
import com.pruebasTiendas3b.model.Personajes;
import com.pruebasTiendas3b.service.IStarWarsService;

/**
 * Servicio Web de Tiendas 3b - personajes de Star Wars
 * @author Dev-JezEL
 * @since 01-07-2025
 *
 */

@RequestMapping("/api/v1/starwars/")
@RestController
@CrossOrigin()
public class StarWarsController {

	@Autowired
	private IStarWarsService starWarsService;

	/**
	 * Metodo utilizado para registrar todos los personajes y films mediante un json
	 * @param personajesDTO
	 */
	@PostMapping("/people")
	public void registrarPersonajes(@RequestBody List<PersonajeDTO> personajesDTO) {
		starWarsService.guardarPersonajes(personajesDTO);
	}

	/**
	 * Metodo para consultar todos los personajes mediante paginado y cantidad
	 * @return
	 */
	@GetMapping("/people")
	public Page<Personajes> obtenerPersonajes(@RequestParam int page, @RequestParam int size) {
		return starWarsService.obtenerPersonajes(page, size);
	}

	/**
	 * Metodo para consultar personajes mediante su identificador
	 * @param idPersonaje
	 * @return
	 */
	@GetMapping("/people/{idPersonaje}")
	public Optional<Personajes> obtenerPersonajeById(@PathVariable Long idPersonaje) {
		return starWarsService.obtenerPersonajePorId(idPersonaje);
	}

	/**
	 * Metodo para consultar personajes mediante nombre, homeworld, gender y haircolor
	 * @param name
	 * @param homeworld
	 * @param gender
	 * @param haircolor
	 * @return
	 */
	@GetMapping("/search/{name}/{homeworld}/{gender}/{haircolor}")
	public Optional<Personajes> obtenerPersonaje(@PathVariable String name, @PathVariable String homeworld,
			@PathVariable String gender, @PathVariable String haircolor) {
		return starWarsService.obtenerPersonajePorNameHomeWorldGenderHairColor(name, homeworld, gender, haircolor);
	}

}
