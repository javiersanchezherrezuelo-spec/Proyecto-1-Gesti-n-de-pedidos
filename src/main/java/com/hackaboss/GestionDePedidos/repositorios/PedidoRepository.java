package com.hackaboss.GestionDePedidos.repositorios;

import com.hackaboss.GestionDePedidos.entidades.EstadoPedido;
import com.hackaboss.GestionDePedidos.entidades.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {


    Pedido findByCodigo(String codigo);


    List<Pedido> findByEstadoOrderByFechaCreacionAsc(EstadoPedido estado);

    List<Pedido> findAllByOrderByFechaCreacionAsc();
}
