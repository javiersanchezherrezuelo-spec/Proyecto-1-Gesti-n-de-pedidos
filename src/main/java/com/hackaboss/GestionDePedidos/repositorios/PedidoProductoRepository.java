package com.hackaboss.GestionDePedidos.repositorios;

import com.hackaboss.GestionDePedidos.entidades.PedidoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Repository
public interface PedidoProductoRepository extends JpaRepository<PedidoProducto, Long> {

    PedidoProducto findByPedidoIdAndProductoId(Long pedidoId, Long productoId);


    List<PedidoProducto> findByPedidoId(Long pedidoId);


    @Transactional
    void deleteByPedidoIdAndProductoId(Long pedidoId, Long productoId);
}
