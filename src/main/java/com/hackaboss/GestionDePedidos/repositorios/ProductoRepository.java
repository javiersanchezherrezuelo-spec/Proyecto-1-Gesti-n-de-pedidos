package com.hackaboss.GestionDePedidos.repositorios;

import com.hackaboss.GestionDePedidos.entidades.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {


    List<Producto> findByActivoTrue();


    List<Producto> findByCategoriaId(Long categoriaId);


    List<Producto> findByActivoTrueAndCategoriaId(Long categoriaId);
}
