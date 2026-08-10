package com.hackaboss.gestionpedidos.services;

import com.hackaboss.gestionpedidos.dto.TerminalDTO;
import com.hackaboss.gestionpedidos.entities.Terminal;
import com.hackaboss.gestionpedidos.exceptions.ConflictException;
import com.hackaboss.gestionpedidos.exceptions.NotFoundException;
import com.hackaboss.gestionpedidos.repositories.TerminalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TerminalService {

    private final TerminalRepository terminalRepository;

    public TerminalService(TerminalRepository terminalRepository) {
        this.terminalRepository = terminalRepository;
    }

    public List<TerminalDTO> listarTerminales() {

        return terminalRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public TerminalDTO buscarPorId(Long id) {

        Terminal terminal = terminalRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Terminal no encontrada con id: " + id
                        )
                );

        return convertirADTO(terminal);
    }

    public TerminalDTO crearTerminal(TerminalDTO dto) {

        if (terminalRepository.existsByNombre(dto.getNombre())) {
            throw new ConflictException(
                    "Ya existe un terminal con el nombre: "
                            + dto.getNombre()
            );
        }

        Terminal terminal = new Terminal();

        terminal.setNombre(dto.getNombre());

        Terminal guardada = terminalRepository.save(terminal);

        return convertirADTO(guardada);
    }

    public TerminalDTO actualizarTerminal(Long id, TerminalDTO dto) {

        Terminal terminal = terminalRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Terminal no encontrada con id: " + id
                        )
                );

        terminal.setNombre(dto.getNombre());

        Terminal actualizada = terminalRepository.save(terminal);

        return convertirADTO(actualizada);
    }

    public void eliminarTerminal(Long id) {

        if (!terminalRepository.existsById(id)) {
            throw new NotFoundException(
                    "Terminal no encontrada con id: " + id
            );
        }

        terminalRepository.deleteById(id);
    }

    private TerminalDTO convertirADTO(Terminal terminal) {

        TerminalDTO dto = new TerminalDTO();

        dto.setId(terminal.getId());
        dto.setNombre(terminal.getNombre());

        return dto;
    }
}