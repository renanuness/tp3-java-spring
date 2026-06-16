package com.renan.tp3.presentation.controllers;

import com.renan.tp3.domain.services.TreinoService;
import com.renan.tp3.presentation.dtos.TreinoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/treinos")
public class TreinoController {
    @Autowired
    private final TreinoService service;

    public TreinoController(TreinoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody TreinoDto treinoDto){
        var treino = service.cadastrar(treinoDto);
        return ResponseEntity.ok(treinoDto);
    }
}
