package com.gerencimaneto.treinos.gerenciamentotreinos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.gerencimaneto.treinos.gerenciamentotreinos.model.Personal;
import com.gerencimaneto.treinos.gerenciamentotreinos.repository.PersonalRepository;

@RestController
@RequestMapping("/personais")
@CrossOrigin(origins = "*")
public class PersonalController {

    @Autowired
    private PersonalRepository personalRepository;

    @GetMapping
    public List<Personal> listar() {
        return personalRepository.findAll();
    }

    @PostMapping
    public Personal criar(@RequestBody Personal personal) {
        return personalRepository.save(personal);
    }

    @GetMapping("/{id}")
    public Personal buscar(@PathVariable Long id) {
        return personalRepository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Personal atualizar(@PathVariable Long id, @RequestBody Personal personalAtualizado) {
        Personal personal = personalRepository.findById(id).orElseThrow();
        personal.setNome(personalAtualizado.getNome());
        personal.setEmail(personalAtualizado.getEmail());
        personal.setSenha(personalAtualizado.getSenha());
        return personalRepository.save(personal);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        personalRepository.deleteById(id);
    }
}
