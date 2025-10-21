package com.gerencimaneto.treinos.gerenciamentotreinos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}
