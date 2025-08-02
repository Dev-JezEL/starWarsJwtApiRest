package com.pruebasTiendas3b.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class PersonajeDTO {
	private String name;
	private Float height;
	private Float mass;
	private String hairColor;
	private String gender;
	private String homeworld;
	private LocalDate dob;
	private String img;
	private List<FilmDTO> films;
}
