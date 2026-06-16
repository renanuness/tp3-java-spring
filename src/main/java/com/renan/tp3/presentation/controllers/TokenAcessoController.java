package com.renan.tp3.presentation.controllers;


import com.renan.tp3.domain.services.TokenAcessoService;
import com.renan.tp3.redis.TokenRequest;
import com.renan.tp3.redis.TokenResponse;
import com.renan.tp3.redis.ValidacaoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/token")
public class TokenAcessoController {

    private final TokenAcessoService tokenAcessoService;

    public TokenAcessoController(TokenAcessoService tokenAcessoService) {
        this.tokenAcessoService = tokenAcessoService;
    }

    @PostMapping("/gerar-token")
    public ResponseEntity<TokenResponse> gerarToken(@RequestBody TokenRequest request) {
        if (request.getAlunoId() == null) {
            TokenResponse errorResponse = new TokenResponse();
            errorResponse.setMensagem("ID do aluno é obrigatório!");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        String nomeAluno = request.getNomeAluno() != null ?
                request.getNomeAluno() : "Aluno " + request.getAlunoId();

        TokenResponse response = tokenAcessoService.gerarToken(
                request.getAlunoId(), nomeAluno);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/validar-token")
    public ResponseEntity<ValidacaoResponse> validarToken(@RequestParam String token) {
        if (token == null || token.trim().isEmpty()) {
            ValidacaoResponse errorResponse = new ValidacaoResponse();
            errorResponse.setValido(false);
            errorResponse.setMensagem("Token é obrigatório!");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        ValidacaoResponse response = tokenAcessoService.validarToken(token.trim().toUpperCase());

        if (response.isValido()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body(response);
        }
    }
}
