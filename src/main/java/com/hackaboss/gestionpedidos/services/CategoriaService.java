package com.hackaboss.gestionpedidos.services;

import com.hackaboss.gestionpedidos.dto.CategoriaDTO;
import com.hackaboss.gestionpedidos.entities.Categoria;
import com.hackaboss.gestionpedidos.exceptions.ConflictException;
import com.hackaboss.gestionpedidos.exceptions.NotFoundException;
import com.hackaboss.gestionpedidos.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaDTO> listarCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public CategoriaDTO buscarPorId(Long id) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Categoría no encontrada con id: " + id
                        )
                );

        return convertirADTO(categoria);
    }

    public CategoriaDTO crearCategoria(CategoriaDTO dto) {

        if (categoriaRepository.existsByNombre(dto.getNombre())) {
            throw new ConflictException(
                    "Ya existe una categoría con el nombre: "
                            + dto.getNombre()
            );
        }

        Categoria categoria = new Categoria();

        categoria.setNombre(dto.getNombre());

        Categoria guardada = categoriaRepository.save(categoria);

        return convertirADTO(guardada);
    }

    public CategoriaDTO actualizarCategoria(Long id, CategoriaDTO dto) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Categoría no encontrada con id: " + id
                        )
                );

        categoria.setNombre(dto.getNombre());

        Categoria actualizada = categoriaRepository.save(categoria);

        return convertirADTO(actualizada);
    }

    public void eliminarCategoria(Long id) {

        if (!categoriaRepository.existsById(id)) {
            throw new NotFoundException(
                    "Categoría no encontrada con id: " + id
            );
        }

        categoriaRepository.deleteById(id);
    }

    private CategoriaDTO convertirADTO(Categoria categoria) {

        CategoriaDTO dto = new CategoriaDTO();

        dto.setId(categoria.getId());
        dto.setNombre(categoria.getNombre());

        return dto;
    }
}