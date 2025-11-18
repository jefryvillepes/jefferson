package com.example.pescadito;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PescaditoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PescaditoApplication.class, args);
	}

}
// En mi proyecto se aplican tres patrones de diseño: MVC, porque separa la estructura en Model, Controller y la vista representada por
// las respuestas JSON; Repository, que encapsula todo
//  el acceso a la
//  base de datos
//  evitando mezclar lógica con consultas; y
//  Service, que concentra la lógica de negocio para mantener los controladores limpios.
//  Estos patrones se usan para lograr un código más ordenado, fácil de mantener, escalable y con responsabilidades bien definidas