package com.pruebasTiendas3b.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pruebasTiendas3b.model.Personajes;

@Repository
public interface StarWarsRepository extends JpaRepository<Personajes, Long> {

	public Optional<Personajes> findByNameAndHomeworldAndGenderAndHairColor(String name, String homeworld,
			String gender, String hairColor);
}
