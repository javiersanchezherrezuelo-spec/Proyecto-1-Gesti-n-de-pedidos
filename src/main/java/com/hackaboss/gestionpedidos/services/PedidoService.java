package com.hackaboss.gestionpedidos.services;

import com.hackaboss.gestionpedidos.dto.PedidoDTO;
import com.hackaboss.gestionpedidos.dto.PedidoProductoDTO;
import com.hackaboss.gestionpedidos.entities.Pedido;
import com.hackaboss.gestionpedidos.entities.PedidoProducto;
import com.hackaboss.gestionpedidos.entities.Terminal;
import com.hackaboss.gestionpedidos.enums.EstadoPedido;
import com.hackaboss.gestionpedidos.exceptions.NotFoundException;
import com.hackaboss.gestionpedidos.repositories.PedidoRepository;
import com.hackaboss.gestionpedidos.repositories.TerminalRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final TerminalRepository terminalRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            TerminalRepository terminalRepository) {

        this.pedidoRepository = pedidoRepository;
        this.terminalRepository = terminalRepository;
    }

    public PedidoDTO crearPedido(Long terminalId) {

        Terminal terminal = terminalRepository.findById(terminalId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Terminal no encontrada con id: " + terminalId
                        )
                );

        Pedido pedido = new Pedido();

        pedido.setCodigo(generarCodigo());
        pedido.setFechaCreacion(LocalDateTime.now());
        pedido.setEstado(EstadoPedido.CREADO);
        pedido.setTerminal(terminal);

        Pedido guardado = pedidoRepository.save(pedido);

        return convertirADTO(guardado);
    }

    public PedidoDTO buscarPorId(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Pedido no encontrado con id: " + id
                        )
                );

        return convertirADTO(pedido);
    }

    public PedidoDTO buscarPorCodigo(String codigo) {

        Pedido pedido = pedidoRepository.findByCodigo(codigo)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Pedido no encontrado con código: " + codigo
                        )
                );

        return convertirADTO(pedido);
    }

    public List<PedidoDTO> listarPedidos(EstadoPedido estado) {

        List<Pedido> pedidos;

        if (estado != null) {
            pedidos = pedidoRepository
                    .findByEstadoOrderByFechaCreacionAsc(estado);
        } else {
            pedidos = pedidoRepository
                    .findAllByOrderByFechaCreacionAsc();
        }

        return pedidos.stream()
                .map(this::convertirADTO)
                .toList();
    }

    public PedidoDTO cambiarEstado(
            Long pedidoId,
            EstadoPedido nuevoEstado) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Pedido no encontrado con id: " + pedidoId
                        )
                );

        pedido.setEstado(nuevoEstado);

        Pedido actualizado = pedidoRepository.save(pedido);

        return convertirADTO(actualizado);
    }

    private String generarCodigo() {

        String codigo;

        do {
            int numero = 100 + (int) (Math.random() * 900);
            codigo = "A" + numero;

        } while (pedidoRepository.findByCodigo(codigo).isPresent());

        return codigo;
    }

    private PedidoDTO convertirADTO(Pedido pedido) {

        PedidoDTO dto = new PedidoDTO();

        dto.setId(pedido.getId());
        dto.setCodigo(pedido.getCodigo());
        dto.setFechaCreacion(pedido.getFechaCreacion());
        dto.setEstado(pedido.getEstado());

        if (pedido.getTerminal() != null) {
            dto.setTerminalId(
                    pedido.getTerminal().getId()
            );
        }

        List<PedidoProductoDTO> productos =
                pedido.getProductos()
                        .stream()
                        .map(this::convertirProductoDTO)
                        .toList();

        dto.setProductos(productos);

        BigDecimal total = productos.stream()
                .map(PedidoProductoDTO::getSubtotal)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );

        dto.setTotal(total);

        return dto;
    }

    private PedidoProductoDTO convertirProductoDTO(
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