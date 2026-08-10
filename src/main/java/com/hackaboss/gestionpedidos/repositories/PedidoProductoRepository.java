package com.hackaboss.gestionpedidos.repositories;

import com.hackaboss.gestionpedidos.entities.PedidoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PedidoProductoRepository extends JpaRepository<PedidoProducto, Long> {

    Optional<PedidoProducto> findByPedidoIdAndProductoId(Long pedidoId, Long productoId);
}