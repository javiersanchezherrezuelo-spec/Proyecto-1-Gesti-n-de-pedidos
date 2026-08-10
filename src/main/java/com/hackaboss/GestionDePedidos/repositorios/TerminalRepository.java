package com.hackaboss.GestionDePedidos.repositorios;

import com.hackaboss.GestionDePedidos.entidades.Terminal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TerminalRepository extends JpaRepository<Terminal, Long> {

    Terminal findByNombreIgnoreCase(String nombre);
}
