package com.hackaboss.gestionpedidos.dto;

import com.hackaboss.gestionpedidos.enums.EstadoPedido;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {

    private Long id;
    private String codigo;
    private LocalDateTime fechaCreacion;
    private EstadoPedido estado;
    private Long terminalId;
    private List<PedidoProductoDTO> productos;
    private BigDecimal total;
}