package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByCorreoIgnoreCase(String correo);

    Optional<Cliente> findByCorreoIgnoreCase(String correo);
}
