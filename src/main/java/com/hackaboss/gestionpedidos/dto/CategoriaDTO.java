package com.hackaboss.gestionpedidos.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoriaDTO {
	private Long id;
	private String nombre;
	private List<String> productos;
}
