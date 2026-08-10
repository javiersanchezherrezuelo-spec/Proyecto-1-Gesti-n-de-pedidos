package com.hackaboss.gestionpedidos.controllers;

import com.hackaboss.gestionpedidos.dto.PedidoDTO;
import com.hackaboss.gestionpedidos.dto.PedidoProductoDTO;
import com.hackaboss.gestionpedidos.enums.EstadoPedido;
import com.hackaboss.gestionpedidos.services.PedidoProductoService;
import com.hackaboss.gestionpedidos.services.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoProductoService pedidoProductoService;

    public PedidoController(
            PedidoService pedidoService,
            PedidoProductoService pedidoProductoService) {

        this.pedidoService = pedidoService;
        this.pedidoProductoService = pedidoProductoService;
    }

    @PostMapping
    public ResponseEntity<PedidoDTO> crearPedido(
            @RequestParam Long terminalId) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedidoService.crearPedido(terminalId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                pedidoService.buscarPorId(id)
        );
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<PedidoDTO> buscarPorCodigo(
            @PathVariable String codigo) {

        return ResponseEntity.ok(
                pedidoService.buscarPorCodigo(codigo)
        );
    }

    @GetMapping
    public ResponseEntity<List<PedidoDTO>> listarPedidos(
            @RequestParam(required = false) EstadoPedido estado) {

        return ResponseEntity.ok(
                pedidoService.listarPedidos(estado)
        );
    }

    @PostMapping("/{pedidoId}/productos")
    public ResponseEntity<PedidoProductoDTO> agregarProducto(
            @PathVariable Long pedidoId,
            @RequestBody PedidoProductoDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        pedidoProductoService.agregarProducto(
                                pedidoId,
                                dto
                        )
                );
    }

    @DeleteMapping("/{pedidoId}/productos/{productoId}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable Long pedidoId,
            @PathVariable Long productoId) {

        pedidoProductoService.eliminarProducto(
                pedidoId,
                productoId
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{pedidoId}/estado")
    public ResponseEntity<PedidoDTO> cambiarEstado(
            @PathVariable Long pedidoId,
            @RequestParam EstadoPedido estado) {

        return ResponseEntity.ok(
                pedidoService.cambiarEstado(
                        pedidoId,
                        estado
                )
        );
    }
}