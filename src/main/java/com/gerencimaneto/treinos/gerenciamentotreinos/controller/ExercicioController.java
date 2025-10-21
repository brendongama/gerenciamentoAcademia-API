package com.gerencimaneto.treinos.gerenciamentotreinos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Exercicio;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Treino;
import com.gerencimaneto.treinos.gerenciamentotreinos.repository.ExercicioRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.repository.TreinoRepository;

@RestController
@RequestMapping("/exercicios")
@CrossOrigin(origins = "*")
public class ExercicioController {

    @Autowired
    private ExercicioRepository exercicioRepository;

    @Autowired
    private TreinoRepository treinoRepository;

    @GetMapping
    public List<Exercicio> listar() {
        return exercicioRepository.findAll();
    }

    @PostMapping
    public Exercicio criar(@RequestBody Exercicio exercicio) {
        return exercicioRepository.save(exercicio);
    }

    @GetMapping("/treino/{treinoId}")
    public List<Exercicio> listarPorTreino(@PathVariable Long treinoId) {
        Treino treino = treinoRepository.findById(treinoId).orElseThrow();
        return exercicioRepository.findByTreino(treino);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        exercicioRepository.deleteById(id);
    }
}
