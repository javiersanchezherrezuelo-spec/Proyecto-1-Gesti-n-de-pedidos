package com.hackaboss.gestionpedidos.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PedidoProductoDTO {
	
	private Long id;
	private String pedidoId;
	private Long productoId;
	private String productoNombre;
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
	
}
