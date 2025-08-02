package com.pruebasTiendas3b.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin()
public class HelloController {

	private final static Logger log = LoggerFactory.getLogger(HelloController.class);

	@GetMapping({ "/hello" })
	public String hello() {
		return "Hello World Tiendas 3B Web Service";
	}

}
