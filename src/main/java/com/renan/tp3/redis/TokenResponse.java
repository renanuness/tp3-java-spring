package com.renan.tp3.redis;

import java.time.LocalDateTime;

public class TokenResponse {
    private String token;
    private Long alunoId;
    private String nomeAluno;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataExpiracao;
    private String mensagem;

    public TokenResponse() {}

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

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}