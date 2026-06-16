package com.renan.tp3.presentation.controllers;

import com.renan.tp3.domain.models.Aluno;
import com.renan.tp3.domain.services.AlunoService;
import com.renan.tp3.presentation.dtos.AlunoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/alunos")
public class AlunoController {
    @Autowired
    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @GetMapping("ativos")
    public ResponseEntity listarAtivos() {
        return ResponseEntity.ok(service.listarAtivos());
    }

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody AlunoDto alunoDto){
        var aluno = service.cadastrar(alunoDto);
        return ResponseEntity.ok(alunoDto);
    }

    @GetMapping("ranking")
    public ResponseEntity ranking(){
        var alunos = service.ranking();
        return ResponseEntity.ok(alunos);
    }
}
