package com.hackaboss.GestionDePedidos.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
public class PedidoProducto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne //muchos items pertenecen a un pedido
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne // muchos items pueden ser del mismo producto
    @JoinColumn(name = "producto_id")
    private Producto producto; //

    private Integer cantidad;

    private BigDecimal precioUnitario;
}
