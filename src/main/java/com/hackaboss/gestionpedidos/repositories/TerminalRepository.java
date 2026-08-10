package com.hackaboss.gestionpedidos.repositories;

import com.hackaboss.gestionpedidos.entities.Terminal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TerminalRepository extends JpaRepository<Terminal, Long> {
    boolean existsByNombre(String nombre);
}