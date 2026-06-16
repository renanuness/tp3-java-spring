package com.renan.tp3.redis;

public class ValidacaoResponse {
    private boolean valido;
    private String token;
    private Long alunoId;
    private String nomeAluno;
    private String mensagem;
    private long tempoRestanteSegundos;

    public ValidacaoResponse() {}

    public boolean isValido() { return valido; }
    public void setValido(boolean valido) { this.valido = valido; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getAlunoId() { return alunoId; }
    public void setAlunoId(Long alunoId) { this.alunoId = alunoId; }

    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public long getTempoRestanteSegundos() { return tempoRestanteSegundos; }
    public void setTempoRestanteSegundos(long tempoRestanteSegundos) { this.tempoRestanteSegundos = tempoRestanteSegundos; }
}
