package com.pruebasTiendas3b.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pruebasTiendas3b.dto.PersonajeDTO;
import com.pruebasTiendas3b.model.Films;
import com.pruebasTiendas3b.model.Personajes;
import com.pruebasTiendas3b.repository.StarWarsRepository;
import com.pruebasTiendas3b.service.IStarWarsService;

@Service
public class StarWarsServiceImpl implements IStarWarsService {

//	private final static Logger log = LoggerFactory.getLogger(StarWarsServiceImpl.class);

	@Autowired
	private StarWarsRepository starWarsRepo;

	@Override
	public void guardarPersonajes(List<PersonajeDTO> personajesDTO) {
		List<Personajes> personajes = new ArrayList<>();

		for (PersonajeDTO dto : personajesDTO) {
			Personajes personaje = new Personajes();
			personaje.setName(dto.getName());
			personaje.setHeight(dto.getHeight());
			personaje.setMass(dto.getMass());
			personaje.setHairColor(dto.getHairColor());
			personaje.setGender(dto.getGender());
			personaje.setHomeworld(dto.getHomeworld());
			personaje.setDob(dto.getDob());
			personaje.setImg(dto.getImg());

			List<Films> peliculas = dto.getFilms().stream().map(f -> {
				Films film = new Films();
				film.setTitle(f.getTitle());
				film.setYear(f.getYear());
				film.setPersonaje(personaje); // Relación bidireccional
				return film;
			}).collect(Collectors.toList());

			personaje.setFilms(peliculas);
			personajes.add(personaje);
		}

		starWarsRepo.saveAll(personajes);

	}

	@Override
	public Optional<Personajes> obtenerPersonajePorId(Long idPersonaje) {
		return starWarsRepo.findById(idPersonaje);
	}

	@Override
	public Page<Personajes> obtenerPersonajes(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		return starWarsRepo.findAll(pageable);
	}

	@Override
	public Optional<Personajes> obtenerPersonajePorNameHomeWorldGenderHairColor(String name, String homeworld,
			String gender, String haircolor) {
		return starWarsRepo.findByNameAndHomeworldAndGenderAndHairColor(name, homeworld, gender, haircolor);
	}

}
