package com.hackaboss.gestionpedidos.repositories;

import com.hackaboss.gestionpedidos.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByActivo(Boolean activo);

    List<Producto> findByCategoriaId(Long categoriaId);

    List<Producto> findByActivoAndCategoriaId(Boolean activo, Long categoriaId);

    boolean existsByNombre(String nombre);
}