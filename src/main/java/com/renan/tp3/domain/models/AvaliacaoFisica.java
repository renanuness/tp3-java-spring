package com.renan.tp3.domain.models;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "avaliacoes_fisicas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AvaliacaoFisica {
    @Id
    private String id;
    private Long alunoId;
    private double peso;
    private int altura;
    private double percentualGordura;
    private String anotacoesMedica;

    public AvaliacaoFisica(Long alunoId, double peso, int altura, double percentualGordura, String anotacoesMedica){
        this.alunoId = alunoId;
        this.peso = peso;
        this.altura = altura;
        this.percentualGordura = percentualGordura;
        this.anotacoesMedica = anotacoesMedica;
    }
}
