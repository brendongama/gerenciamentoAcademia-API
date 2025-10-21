package com.gerencimaneto.treinos.gerenciamentotreinos.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Exercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int series;
    private int repeticoes;
    private String link; // link do vídeo do YouTube

    @ManyToOne
    @JoinColumn(name = "treino_id")
    private Treino treino;
}

