package com.hackaboss.gestionpedidos.controllers;

import com.hackaboss.gestionpedidos.dto.TerminalDTO;
import com.hackaboss.gestionpedidos.services.TerminalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/terminales")
public class TerminalController {

    private final TerminalService terminalService;

    public TerminalController(TerminalService terminalService) {
        this.terminalService = terminalService;
    }

    @GetMapping
    public ResponseEntity<List<TerminalDTO>> listarTerminales() {
        return ResponseEntity.ok(
                terminalService.listarTerminales()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TerminalDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                terminalService.buscarPorId(id)
        );
    }

    @PostMapping
    public ResponseEntity<TerminalDTO> crearTerminal(
            @RequestBody TerminalDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(terminalService.crearTerminal(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TerminalDTO> actualizarTerminal(
            @PathVariable Long id,
            @RequestBody TerminalDTO dto) {

        return ResponseEntity.ok(
                terminalService.actualizarTerminal(id, dto)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTerminal(
            @PathVariable Long id) {

        terminalService.eliminarTerminal(id);

        return ResponseEntity.noContent().build();
    }
}