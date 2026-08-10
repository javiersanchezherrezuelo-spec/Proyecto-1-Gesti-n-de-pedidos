package com.hackaboss.gestionpedidos.services;

import com.hackaboss.gestionpedidos.dto.PedidoProductoDTO;
import com.hackaboss.gestionpedidos.entities.Pedido;
import com.hackaboss.gestionpedidos.entities.PedidoProducto;
import com.hackaboss.gestionpedidos.entities.Producto;
import com.hackaboss.gestionpedidos.exceptions.BadRequestException;
import com.hackaboss.gestionpedidos.exceptions.NotFoundException;
import com.hackaboss.gestionpedidos.repositories.PedidoProductoRepository;
import com.hackaboss.gestionpedidos.repositories.PedidoRepository;
import com.hackaboss.gestionpedidos.repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PedidoProductoService {

    private final PedidoProductoRepository pedidoProductoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public PedidoProductoService(
            PedidoProductoRepository pedidoProductoRepository,
            PedidoRepository pedidoRepository,
            ProductoRepository productoRepository) {

        this.pedidoProductoRepository = pedidoProductoRepository;
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    public PedidoProductoDTO agregarProducto(
            Long pedidoId,
            PedidoProductoDTO dto) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Pedido no encontrado con id: " + pedidoId
                        )
                );

        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() ->
                        new NotFoundException(
                                "Producto no encontrado con id: "
                                        + dto.getProductoId()
                        )
                );

        if (!producto.getActivo()) {
            throw new BadRequestException(
                    "El producto está desactivado"
            );
        }

        if (dto.getCantidad() == null || dto.getCantidad() <= 0) {
            throw new BadRequestException(
                    "La cantidad debe ser mayor que cero"
            );
        }

        PedidoProducto pedidoProducto =
                pedidoProductoRepository
                        .findByPedidoIdAndProductoId(
                                pedidoId,
                                dto.getProductoId()
                        )
                        .orElse(null);

        if (pedidoProducto != null) {

            pedidoProducto.setCantidad(
                    pedidoProducto.getCantidad()
                            + dto.getCantidad()
            );

        } else {

            pedidoProducto = new PedidoProducto();

            pedidoProducto.setPedido(pedido);
            pedidoProducto.setProducto(producto);
            pedidoProducto.setCantidad(dto.getCantidad());

            // Guardamos el precio del producto
            // en el momento de añadirlo al pedido.
            pedidoProducto.setPrecioUnitario(
                    producto.getPrecio()
            );
        }

        PedidoProducto guardado =
                pedidoProductoRepository.save(pedidoProducto);

        return convertirADTO(guardado);
    }

    public void eliminarProducto(
            Long pedidoId,
            Long productoId) {

        PedidoProducto pedidoProducto =
                pedidoProductoRepository
                        .findByPedidoIdAndProductoId(
                                pedidoId,
                                productoId
                        )
                        .orElseThrow(() ->
                                new NotFoundException(
                                        "El producto no está en el pedido"
                                )
                        );

        pedidoProductoRepository.delete(pedidoProducto);
    }

    private PedidoProductoDTO convertirADTO(
            PedidoProducto pedidoProducto) {

        PedidoProductoDTO dto = new PedidoProductoDTO();

        dto.setProductoId(
                pedidoProducto.getProducto().getId()
        );

        dto.setProductoNombre(
                pedidoProducto.getProducto().getNombre()
        );

        dto.setCantidad(
                pedidoProducto.getCantidad()
        );

        dto.setPrecioUnitario(
                pedidoProducto.getPrecioUnitario()
        );

        BigDecimal subtotal =
                pedidoProducto.getPrecioUnitario()
                        .multiply(
                                BigDecimal.valueOf(
                                        pedidoProducto.getCantidad()
                                )
                        );

        dto.setSubtotal(subtotal);

        return dto;
    }
}