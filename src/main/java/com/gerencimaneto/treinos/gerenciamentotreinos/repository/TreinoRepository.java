package com.gerencimaneto.treinos.gerenciamentotreinos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Treino;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Usuario;
import java.util.List;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
    List<Treino> findByUsuario(Usuario usuario);
}

