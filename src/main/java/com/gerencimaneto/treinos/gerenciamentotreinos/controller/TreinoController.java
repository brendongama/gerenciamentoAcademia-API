package com.gerencimaneto.treinos.gerenciamentotreinos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Treino;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Usuario;
import com.gerencimaneto.treinos.gerenciamentotreinos.repository.TreinoRepository;
import com.gerencimaneto.treinos.gerenciamentotreinos.repository.UsuarioRepository;

@RestController
@RequestMapping("/treinos")
@CrossOrigin(origins = "*")
public class TreinoController {

    @Autowired
    private TreinoRepository treinoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Treino> listar() {
        return treinoRepository.findAll();
    }

    @PostMapping
    public Treino criar(@RequestBody Treino treino) {
        return treinoRepository.save(treino);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Treino> listarPorUsuario(@PathVariable Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow();
        return treinoRepository.findByUsuario(usuario);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        treinoRepository.deleteById(id);
    }
}
