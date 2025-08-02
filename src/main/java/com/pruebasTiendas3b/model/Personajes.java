package com.pruebasTiendas3b.model;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "personajes")
public class Personajes {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(length = 100)
	private String name;
	
	@Column
	private Float height;
	
	@Column
	private Float mass;
	
	@Column(length = 30)
	private String hairColor;
	
	@Column(length = 10)
	private String gender;
	
	@Column(length = 30)
	private String homeworld;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd") 
    @JsonFormat(pattern = "yyyy-MM-dd") 
    private LocalDate dob;
	
    @OneToMany(mappedBy = "personaje", cascade = CascadeType.ALL) // orphanRemoval = true
    private List<Films> films;
	
	@Column(length = 255)
	private String img;
}
