package com.hackaboss.GestionDePedidos.entidades;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigo;
    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;

    private LocalDateTime fechaCreacion;

    private BigDecimal total;

    @ManyToOne // muchos pedidos se hacen desde un terminal
    @JoinColumn(name = "terminal_id")
    private Terminal terminal;

    @ToString.Exclude
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    // cascade = ALL: si borramos el pedido, se borran sus items automaticamente
    // orphanRemoval = true: si quitamos un item de la lista, se borra de la BD
    private List<PedidoProducto> items = new ArrayList<>();
