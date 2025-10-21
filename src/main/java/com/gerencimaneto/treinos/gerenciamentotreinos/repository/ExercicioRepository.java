package com.gerencimaneto.treinos.gerenciamentotreinos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Exercicio;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Treino;
import java.util.List;

public interface ExercicioRepository extends JpaRepository<Exercicio, Long> {
    List<Exercicio> findByTreino(Treino treino);
}
