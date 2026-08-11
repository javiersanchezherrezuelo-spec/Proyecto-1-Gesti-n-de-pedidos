package com.hackaboss.gestionpedidos.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoDTO {
	private Long id;
	private String nombre;
	private BigDecimal precio;
	private String urlFoto;
	private Boolean activo = true;
	
	private Long categoriaId;
	private String categoria;
}
