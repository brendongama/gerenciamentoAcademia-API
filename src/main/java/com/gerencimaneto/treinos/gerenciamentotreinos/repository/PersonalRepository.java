package com.gerencimaneto.treinos.gerenciamentotreinos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Personal;
import java.util.Optional;

public interface PersonalRepository extends JpaRepository<Personal, Long> {
    Optional<Personal> findByEmail(String email);
}
