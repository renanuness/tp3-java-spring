package com.renan.tp3.presentation.controllers;

import com.renan.tp3.domain.services.AvaliacaoFisicaService;
import com.renan.tp3.presentation.dtos.AvaliacaoFisicaDto;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/avaliacao-fisica")
public class AvaliacaoFisicaController {
    @Autowired
    private final AvaliacaoFisicaService service;


    public AvaliacaoFisicaController(AvaliacaoFisicaService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity listarPorAluno(@PathVariable Long alunoId){
        return ResponseEntity.ok(service.listarPorAluno(alunoId));
    }

    @PostMapping
    public ResponseEntity salvar(@RequestBody AvaliacaoFisicaDto dto){
        service.cadastrar(dto);
        return ResponseEntity.ok().build();
    }
}
