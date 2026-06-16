package com.renan.tp3.domain.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

//Treino (identificador, nome do treino, foco principal).
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Treino {
    public Treino(String identificador, String nome, String focoPrincipal, Instrutor instrutor) {
        this.identificador = identificador;
        this.nome = nome;
        this.focoPrincipal = focoPrincipal;
        this.instrutor = instrutor;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String identificador;
    private String nome;
    private String focoPrincipal;

    @ManyToOne
    @JoinColumn(name = "instrutor_id")
    private Instrutor instrutor;


    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<AlunoTreino> alunoTreinos = new ArrayList<>();
}
