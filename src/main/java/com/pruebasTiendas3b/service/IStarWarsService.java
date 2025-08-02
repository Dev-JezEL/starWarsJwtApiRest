package com.pruebasTiendas3b.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.pruebasTiendas3b.dto.PersonajeDTO;
import com.pruebasTiendas3b.model.Personajes;

public interface IStarWarsService {

	public void guardarPersonajes(List<PersonajeDTO> personajesDTO);

	public Optional<Personajes> obtenerPersonajePorId(Long idPersonaje);

	public Page<Personajes> obtenerPersonajes(int page, int size);

	public Optional<Personajes> obtenerPersonajePorNameHomeWorldGenderHairColor(String name, String homeworld,
			String gender, String haircolor);
}
