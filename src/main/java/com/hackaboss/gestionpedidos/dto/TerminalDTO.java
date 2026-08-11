package com.hackaboss.gestionpedidos.dto;

import com.hackaboss.gestionpedidos.entidades.Pedido;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class TerminalDTO {
	private Long id;
	private String nombre;
	private List<PedidoDTO> pedidos;
}
