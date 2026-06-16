package com.renan.tp3.redis;

import java.io.Serializable;
import java.time.LocalDateTime;

public class TokenAcesso implements Serializable {

    private String token;
    private Long alunoId;
    private String nomeAluno;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataExpiracao;
    private boolean ativo;

    public TokenAcesso() {}

    public TokenAcesso(String token, Long alunoId, String nomeAluno) {
        this.token = token;
        this.alunoId = alunoId;
        this.nomeAluno = nomeAluno;
        this.dataCriacao = LocalDateTime.now();
        this.dataExpiracao = this.dataCriacao.plusMinutes(5);
        this.ativo = true;
    }

    // Getters e Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getAlunoId() { return alunoId; }
    public void setAlunoId(Long alunoId) { this.alunoId = alunoId; }

    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public LocalDateTime getDataExpiracao() { return dataExpiracao; }
    public void setDataExpiracao(LocalDateTime dataExpiracao) { this.dataExpiracao = dataExpiracao; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public boolean isExpirado() {
        return LocalDateTime.now().isAfter(dataExpiracao);
    }
}
