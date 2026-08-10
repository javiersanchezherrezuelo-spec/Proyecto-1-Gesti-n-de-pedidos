package com.hackaboss.GestionDePedidos.repositorios;

import com.hackaboss.GestionDePedidos.entidades.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Categoria findByNombreIgnoreCase(String nombre);
}
