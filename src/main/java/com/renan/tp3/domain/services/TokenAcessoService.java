package com.renan.tp3.domain.services;

import com.renan.tp3.redis.TokenAcesso;
import com.renan.tp3.redis.TokenResponse;
import com.renan.tp3.redis.ValidacaoResponse;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class TokenAcessoService {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String TOKEN_PREFIX = "token:acesso:";
    private static final long TEMPO_EXPIRACAO_MINUTOS = 5;

    public TokenAcessoService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public TokenResponse gerarToken(Long alunoId, String nomeAluno) {
        String token = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        TokenAcesso tokenAcesso = new TokenAcesso(token, alunoId, nomeAluno);

        String chave = TOKEN_PREFIX + token;
        redisTemplate.opsForValue().set(chave, tokenAcesso,
                Duration.ofMinutes(TEMPO_EXPIRACAO_MINUTOS));

        String chaveAluno = "aluno:token:" + alunoId;
        redisTemplate.opsForValue().set(chaveAluno, token,
                Duration.ofMinutes(TEMPO_EXPIRACAO_MINUTOS));

        TokenResponse response = new TokenResponse();
        response.setToken(token);
        response.setAlunoId(alunoId);
        response.setNomeAluno(nomeAluno);
        response.setDataCriacao(tokenAcesso.getDataCriacao());
        response.setDataExpiracao(tokenAcesso.getDataExpiracao());
        response.setMensagem("Token gerado com sucesso! Válido por 5 minutos.");

        return response;
    }

    public ValidacaoResponse validarToken(String token) {
        String chave = TOKEN_PREFIX + token;
        TokenAcesso tokenAcesso = (TokenAcesso) redisTemplate.opsForValue().get(chave);

        ValidacaoResponse response = new ValidacaoResponse();
        response.setToken(token);

        if (tokenAcesso == null) {
            response.setValido(false);
            response.setMensagem("Token inválido ou expirado!");
            response.setTempoRestanteSegundos(0);
            return response;
        }

        long segundosRestantes = Duration.between(
                LocalDateTime.now(), tokenAcesso.getDataExpiracao()).getSeconds();

        if (segundosRestantes <= 0) {
            redisTemplate.delete(chave);
            String chaveAluno = "aluno:token:" + tokenAcesso.getAlunoId();
            redisTemplate.delete(chaveAluno);

            response.setValido(false);
            response.setMensagem("Token expirado!");
            response.setTempoRestanteSegundos(0);
        } else {
            response.setValido(true);
            response.setAlunoId(tokenAcesso.getAlunoId());
            response.setNomeAluno(tokenAcesso.getNomeAluno());
            response.setMensagem("Token válido! Acesso liberado.");
            response.setTempoRestanteSegundos(segundosRestantes);
        }

        return response;
    }
}
